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
public abstract class koe {
    public static hm4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        hm4 hm4Var = a;
        if (hm4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new cm4(frameLayout, (byte) 3);
                frameLayout.F = new ArrayList();
                fm4 fm4Var = new fm4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                hk4 hk4Var = new hk4(launchActivity, fm4Var);
                ((GestureDetector) hk4Var.b).setIsLongpressEnabled(false);
                st stVar = new st(frameLayout, launchActivity, hk4Var, (byte) 14);
                frameLayout.a = stVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                nrb.s(imageView, pqb.O9, null, PorterDuff.Mode.SRC_IN);
                stVar.addView(imageView);
                stVar.setVisibility(8);
                frameLayout.addView(stVar, que.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(sc6.M0(2131751603, null));
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(24.0f), gl.M(19.0f), gl.M(24.0f), gl.M(19.0f));
                linearLayout.addView(textView, que.o(-1, -2));
                l99 l99Var = new l99(launchActivity, null);
                frameLayout.E = l99Var;
                l99Var.setLayoutManager(new a66());
                l99Var.setAdapter(new s20((hm4) frameLayout, launchActivity));
                l99Var.setOnItemClickListener(new wh4(frameLayout, (byte) 1));
                linearLayout.addView(l99Var, que.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, que.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                hm4 hm4Var2 = a;
                hm4Var2.a.setVisibility(0);
                hsa hsaVar = new hsa(new tl4(0.0f));
                hsaVar.m = dp1.j(1000.0f, 750.0f, 0.75f);
                hsaVar.b(new h10(hm4Var2, (byte) 5));
                hsaVar.h();
            } else {
                hm4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                kha.t1 = z;
                kha.x();
            }
        }
    }
}
