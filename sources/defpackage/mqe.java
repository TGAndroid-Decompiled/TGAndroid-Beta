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
public abstract class mqe {
    public static mm4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        mm4 mm4Var = a;
        if (mm4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new hm4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                km4 km4Var = new km4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                bj4 bj4Var = new bj4(launchActivity, km4Var);
                ((GestureDetector) bj4Var.b).setIsLongpressEnabled(false);
                st stVar = new st(frameLayout, launchActivity, bj4Var, (byte) 14);
                frameLayout.a = stVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                vsb.s(imageView, xrb.O9, null, PorterDuff.Mode.SRC_IN);
                stVar.addView(imageView);
                stVar.setVisibility(8);
                frameLayout.addView(stVar, rwe.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(xd6.M0(2131751603, null));
                textView.setTypeface(hl.o());
                textView.setPadding(hl.M(24.0f), hl.M(19.0f), hl.M(24.0f), hl.M(19.0f));
                linearLayout.addView(textView, rwe.o(-1, -2));
                ra9 ra9Var = new ra9(launchActivity, null);
                frameLayout.E = ra9Var;
                ra9Var.setLayoutManager(new e76());
                ra9Var.setAdapter(new s20((mm4) frameLayout, launchActivity));
                ra9Var.setOnItemClickListener(new di4(frameLayout, (byte) 1));
                linearLayout.addView(ra9Var, rwe.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, rwe.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                mm4 mm4Var2 = a;
                mm4Var2.a.setVisibility(0);
                pta ptaVar = new pta(new yl4(0.0f));
                ptaVar.m = dp1.j(1000.0f, 750.0f, 0.75f);
                ptaVar.b(new h10(mm4Var2, (byte) 5));
                ptaVar.h();
            } else {
                mm4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                qia.t1 = z;
                qia.x();
            }
        }
    }
}
