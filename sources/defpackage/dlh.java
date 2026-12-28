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
public abstract class dlh {
    public static cq4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        cq4 cq4Var = a;
        if (cq4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new xp4(frameLayout, (byte) 2);
                frameLayout.I = new ArrayList();
                aq4 aq4Var = new aq4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.J = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                bf3 bf3Var = new bf3(launchActivity, aq4Var);
                ((GestureDetector) bf3Var.b).setIsLongpressEnabled(false);
                u6a u6aVar = new u6a(frameLayout, launchActivity, bf3Var, (byte) 16);
                frameLayout.a = u6aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231042);
                cke.s(imageView, aje.I9, null, PorterDuff.Mode.SRC_IN);
                u6aVar.addView(imageView);
                u6aVar.setVisibility(8);
                frameLayout.addView(u6aVar, nqh.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ki6.M0(2131751569, null));
                textView.setTypeface(nm.o());
                textView.setPadding(nm.M(24.0f), nm.M(19.0f), nm.M(24.0f), nm.M(19.0f));
                linearLayout.addView(textView, nqh.o(-1, -2));
                kf9 kf9Var = new kf9(launchActivity, null);
                frameLayout.H = kf9Var;
                kf9Var.setLayoutManager(new tb6());
                kf9Var.setAdapter(new m82(frameLayout, launchActivity, false, (byte) 7));
                kf9Var.setOnItemClickListener(new dl4(frameLayout, (byte) 2));
                linearLayout.addView(kf9Var, nqh.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, nqh.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.y0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                cq4 cq4Var2 = a;
                cq4Var2.a.setVisibility(0);
                xxa xxaVar = new xxa(new op4(0.0f));
                xxaVar.m = mq1.k(1000.0f, 750.0f, 0.75f);
                xxaVar.b(new j30(cq4Var2, (byte) 4));
                xxaVar.h();
            } else {
                cq4Var.getClass();
                launchActivity.y0.removeView(a);
                a = null;
            }
            if (z2) {
                fna.t1 = z;
                fna.z();
            }
        }
    }
}
