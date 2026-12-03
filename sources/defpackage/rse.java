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
    public static do4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        do4 do4Var = a;
        if (do4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new xn4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                ao4 ao4Var = new ao4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                nz3 nz3Var = new nz3(launchActivity, ao4Var);
                ((GestureDetector) nz3Var.b).setIsLongpressEnabled(false);
                eu euVar = new eu(frameLayout, launchActivity, nz3Var, (byte) 14);
                frameLayout.a = euVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                uub.s(imageView, wtb.O9, null, PorterDuff.Mode.SRC_IN);
                euVar.addView(imageView);
                euVar.setVisibility(8);
                frameLayout.addView(euVar, sye.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(of6.M0(2131751603, null));
                textView.setTypeface(ol.o());
                textView.setPadding(ol.M(24.0f), ol.M(19.0f), ol.M(24.0f), ol.M(19.0f));
                linearLayout.addView(textView, sye.o(-1, -2));
                lc9 lc9Var = new lc9(launchActivity, null);
                frameLayout.E = lc9Var;
                lc9Var.setLayoutManager(new u86());
                lc9Var.setAdapter(new p30((do4) frameLayout, launchActivity));
                lc9Var.setOnItemClickListener(new uj4(frameLayout, (byte) 1));
                linearLayout.addView(lc9Var, sye.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, sye.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                do4 do4Var2 = a;
                do4Var2.a.setVisibility(0);
                mva mvaVar = new mva(new on4(0.0f));
                mvaVar.m = cq1.j(1000.0f, 750.0f, 0.75f);
                mvaVar.b(new f20(do4Var2, (byte) 4));
                mvaVar.h();
            } else {
                do4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                lka.s1 = z;
                lka.x();
            }
        }
    }
}
