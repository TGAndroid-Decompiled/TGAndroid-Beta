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
public abstract class hue {
    public static no4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        no4 no4Var = a;
        if (no4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new io4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                lo4 lo4Var = new lo4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                or3 or3Var = new or3(launchActivity, lo4Var);
                ((GestureDetector) or3Var.a).setIsLongpressEnabled(false);
                fu fuVar = new fu(frameLayout, launchActivity, or3Var, (byte) 14);
                frameLayout.a = fuVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                jwb.s(imageView, lvb.O9, null, PorterDuff.Mode.SRC_IN);
                fuVar.addView(imageView);
                fuVar.setVisibility(8);
                frameLayout.addView(fuVar, j0f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ag6.M0(2131751603, null));
                textView.setTypeface(pl.o());
                textView.setPadding(pl.M(24.0f), pl.M(19.0f), pl.M(24.0f), pl.M(19.0f));
                linearLayout.addView(textView, j0f.o(-1, -2));
                td9 td9Var = new td9(launchActivity, null);
                frameLayout.E = td9Var;
                td9Var.setLayoutManager(new g96());
                td9Var.setAdapter(new q30((no4) frameLayout, launchActivity));
                td9Var.setOnItemClickListener(new fk4(frameLayout, (byte) 1));
                linearLayout.addView(td9Var, j0f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, j0f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                no4 no4Var2 = a;
                no4Var2.a.setVisibility(0);
                axa axaVar = new axa(new zn4(0.0f));
                axaVar.m = cq1.k(1000.0f, 750.0f, 0.75f);
                axaVar.b(new g20(no4Var2, (byte) 4));
                axaVar.h();
            } else {
                no4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                tla.s1 = z;
                tla.x();
            }
        }
    }
}
