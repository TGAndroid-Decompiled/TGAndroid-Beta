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
public abstract class rse {
    public static fo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        fo4 fo4Var = a;
        if (fo4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new zn4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                co4 co4Var = new co4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                oz3 oz3Var = new oz3(launchActivity, co4Var);
                ((GestureDetector) oz3Var.b).setIsLongpressEnabled(false);
                fu fuVar = new fu(frameLayout, launchActivity, oz3Var, (byte) 14);
                frameLayout.a = fuVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                uub.s(imageView, wtb.O9, null, PorterDuff.Mode.SRC_IN);
                fuVar.addView(imageView);
                fuVar.setVisibility(8);
                frameLayout.addView(fuVar, sye.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(qf6.M0(2131751603, null));
                textView.setTypeface(pl.o());
                textView.setPadding(pl.M(24.0f), pl.M(19.0f), pl.M(24.0f), pl.M(19.0f));
                linearLayout.addView(textView, sye.o(-1, -2));
                mc9 mc9Var = new mc9(launchActivity, null);
                frameLayout.E = mc9Var;
                mc9Var.setLayoutManager(new w86());
                mc9Var.setAdapter(new q30((fo4) frameLayout, launchActivity));
                mc9Var.setOnItemClickListener(new vj4(frameLayout, (byte) 1));
                linearLayout.addView(mc9Var, sye.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, sye.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                fo4 fo4Var2 = a;
                fo4Var2.a.setVisibility(0);
                nva nvaVar = new nva(new qn4(0.0f));
                nvaVar.m = dq1.k(1000.0f, 750.0f, 0.75f);
                nvaVar.b(new g20(fo4Var2, (byte) 4));
                nvaVar.h();
            } else {
                fo4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                mka.s1 = z;
                mka.x();
            }
        }
    }
}
