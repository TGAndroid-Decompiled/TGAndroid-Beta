package defpackage;

import android.graphics.PorterDuff;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public abstract class cpe {
    public static pm4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        pm4 pm4Var = a;
        if (pm4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new km4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                nm4 nm4Var = new nm4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                dj4 dj4Var = new dj4(launchActivity, nm4Var);
                ((GestureDetector) dj4Var.b).setIsLongpressEnabled(false);
                su suVar = new su(frameLayout, launchActivity, dj4Var, (byte) 14);
                frameLayout.a = suVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231039);
                asb.s(imageView, brb.O9, null, PorterDuff.Mode.SRC_IN);
                suVar.addView(imageView);
                suVar.setVisibility(8);
                frameLayout.addView(suVar, dve.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(nd6.M0(2131751579, null));
                textView.setTypeface(hm.o());
                textView.setPadding(hm.L(24.0f), hm.L(19.0f), hm.L(24.0f), hm.L(19.0f));
                linearLayout.addView(textView, dve.o(-1, -2));
                u99 u99Var = new u99(launchActivity, null);
                frameLayout.E = u99Var;
                u99Var.setLayoutManager(new v66());
                u99Var.setAdapter(new s30((pm4) frameLayout, launchActivity));
                u99Var.setOnItemClickListener(new mh4(frameLayout, (byte) 2));
                linearLayout.addView(u99Var, dve.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, dve.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                pm4 pm4Var2 = a;
                pm4Var2.a.setVisibility(0);
                qsa qsaVar = new qsa(new bm4(0.0f));
                qsaVar.m = bq1.j(1000.0f, 750.0f, 0.75f);
                qsaVar.b(new h20(pm4Var2, (byte) 5));
                qsaVar.h();
            } else {
                pm4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                rha.t1 = z;
                rha.x();
            }
        }
    }
}
