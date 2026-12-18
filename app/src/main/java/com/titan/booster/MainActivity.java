
package com.titan.booster;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int dp(int value) {
        return (int) (value * getResources()
            .getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(12, 15, 23));
        getWindow().setNavigationBarColor(Color.rgb(12, 15, 23));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(32), dp(24), dp(24));
        root.setBackgroundColor(Color.rgb(12, 15, 23));

        TextView brand = new TextView(this);
        brand.setText("T I T A N");
        brand.setTextSize(28);
        brand.setTextColor(Color.rgb(0, 220, 190));

        TextView subtitle = new TextView(this);
        subtitle.setText("GAMING PERFORMANCE ENGINE");
        subtitle.setTextSize(11);
        subtitle.setTextColor(Color.LTGRAY);

        TextView status = new TextView(this);
        status.setText("\nSYSTEM STATUS\n\nInitializing TITAN...");
        status.setTextSize(17);
        status.setTextColor(Color.WHITE);

        TextView engine = new TextView(this);
        engine.setText("\n\nPERFORMANCE ENGINE\n\nShizuku: Not connected\n\nGame profiles: 0\n\nMonitoring: Standby");
        engine.setTextSize(15);
        engine.setTextColor(Color.rgb(180, 195, 210));

        root.addView(brand);
        root.addView(subtitle);
        root.addView(status);
        root.addView(engine);

        setContentView(root);
    }
}
