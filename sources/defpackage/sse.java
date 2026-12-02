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
public abstract class sse {
    public static eo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        eo4 eo4Var = a;
        if (eo4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new yn4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                bo4 bo4Var = new bo4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                nz3 nz3Var = new nz3(launchActivity, bo4Var);
                ((GestureDetector) nz3Var.b).setIsLongpressEnabled(false);
                eu euVar = new eu(frameLayout, launchActivity, nz3Var, (byte) 14);
                frameLayout.a = euVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                vub.s(imageView, xtb.O9, null, PorterDuff.Mode.SRC_IN);
                euVar.addView(imageView);
                euVar.setVisibility(8);
                frameLayout.addView(euVar, tye.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(pf6.M0(2131751603, null));
                textView.setTypeface(ol.o());
                textView.setPadding(ol.M(24.0f), ol.M(19.0f), ol.M(24.0f), ol.M(19.0f));
                linearLayout.addView(textView, tye.o(-1, -2));
                mc9 mc9Var = new mc9(launchActivity, null);
                frameLayout.E = mc9Var;
                mc9Var.setLayoutManager(new v86());
                mc9Var.setAdapter(new p30((eo4) frameLayout, launchActivity));
                mc9Var.setOnItemClickListener(new vj4(frameLayout, (byte) 1));
                linearLayout.addView(mc9Var, tye.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, tye.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                eo4 eo4Var2 = a;
                eo4Var2.a.setVisibility(0);
                nva nvaVar = new nva(new pn4(0.0f));
                nvaVar.m = cq1.j(1000.0f, 750.0f, 0.75f);
                nvaVar.b(new f20(eo4Var2, (byte) 4));
                nvaVar.h();
            } else {
                eo4Var.getClass();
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
