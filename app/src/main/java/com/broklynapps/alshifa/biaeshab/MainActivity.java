package com.broklynapps.alshifa.biaeshab;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerSize;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textPageFitResult;
    private String resultText = "";

    private final String[] paperLabels = {
            "A4", "A5", "A3", "Letter", "Legal", "Tabloid", "Executive", "B5"
    };
    private final String[] dimensions = {
            "210 × 297 mm (8.27 × 11.69 in)",
            "148 × 210 mm (5.83 × 8.27 in)",
            "297 × 420 mm (11.69 × 16.54 in)",
            "216 × 279 mm (8.5 × 11 in)",
            "216 × 356 mm (8.5 × 14 in)",
            "279 × 432 mm (11 × 17 in)",
            "184 × 267 mm (7.25 × 10.5 in)",
            "176 × 250 mm (6.93 × 9.84 in)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerSize = findViewById(R.id.spinnerSize);
        btnCalc = findViewById(R.id.btnCalculatePageFit);
        btnCopy = findViewById(R.id.btnCopyPageFit);
        btnShare = findViewById(R.id.btnSharePageFit);
        btnReset = findViewById(R.id.btnResetPageFit);
        resultCard = findViewById(R.id.resultCardPageFit);
        textPageFitResult = findViewById(R.id.textPageFitResult);

        resultCard.setVisibility(View.VISIBLE);
        textPageFitResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        // Set up spinner with array values
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, paperLabels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSize.setAdapter(adapter);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePaperSize();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculatePaperSize() {
        int index = spinnerSize.getSelectedItemPosition();
        resultText = paperLabels[index] + ":\n" + dimensions[index];
        textPageFitResult.setText(resultText);

        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
        // Do not clear input on calculate
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PageFit Result", resultText);
        clipboard.setPrimaryClip(clip);
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        spinnerSize.setSelection(0);
        resultText = "";
        textPageFitResult.setText("Result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}