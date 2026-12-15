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
public abstract class txe {
    public static jp4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        jp4 jp4Var = a;
        if (jp4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new ep4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                hp4 hp4Var = new hp4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                xl4 xl4Var = new xl4(launchActivity, hp4Var);
                ((GestureDetector) xl4Var.b).setIsLongpressEnabled(false);
                p7a p7aVar = new p7a(frameLayout, launchActivity, xl4Var, (byte) 15);
                frameLayout.a = p7aVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                izb.s(imageView, gyb.I9, null, PorterDuff.Mode.SRC_IN);
                p7aVar.addView(imageView);
                p7aVar.setVisibility(8);
                frameLayout.addView(p7aVar, l3f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(ki6.M0(2131751605, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, l3f.o(-1, -2));
                gg9 gg9Var = new gg9(launchActivity, null);
                frameLayout.E = gg9Var;
                gg9Var.setLayoutManager(new qb6());
                gg9Var.setAdapter(new t82((jp4) frameLayout, launchActivity));
                gg9Var.setOnItemClickListener(new al4(frameLayout, (byte) 1));
                linearLayout.addView(gg9Var, l3f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, l3f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                jp4 jp4Var2 = a;
                jp4Var2.a.setVisibility(0);
                pza pzaVar = new pza(new vo4(0.0f));
                pzaVar.m = ds1.n(1000.0f, 750.0f, 0.75f);
                pzaVar.b(new p20(jp4Var2, (byte) 4));
                pzaVar.h();
            } else {
                jp4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                joa.t1 = z;
                joa.x();
            }
        }
    }
}
