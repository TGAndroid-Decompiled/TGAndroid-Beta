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
public abstract class fve {
    public static uo4 a;

    public static void a(LaunchActivity launchActivity, boolean z, boolean z2) {
        boolean z3;
        uo4 uo4Var = a;
        if (uo4Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                ?? frameLayout = new FrameLayout(launchActivity);
                frameLayout.r = new oo4(frameLayout, (byte) 2);
                frameLayout.F = new ArrayList();
                ro4 ro4Var = new ro4(frameLayout);
                frameLayout.e = launchActivity.getSharedPreferences("floating_debug", 0);
                frameLayout.G = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
                wr3 wr3Var = new wr3(launchActivity, ro4Var);
                ((GestureDetector) wr3Var.b).setIsLongpressEnabled(false);
                pu puVar = new pu(frameLayout, launchActivity, wr3Var, (byte) 14);
                frameLayout.a = puVar;
                ImageView imageView = new ImageView(launchActivity);
                imageView.setImageResource(2131231041);
                lxb.s(imageView, nwb.O9, null, PorterDuff.Mode.SRC_IN);
                puVar.addView(imageView);
                puVar.setVisibility(8);
                frameLayout.addView(puVar, k1f.c(56.0f, 56));
                LinearLayout linearLayout = new LinearLayout(launchActivity);
                frameLayout.x = linearLayout;
                linearLayout.setOrientation(1);
                linearLayout.setVisibility(8);
                TextView textView = new TextView(launchActivity);
                frameLayout.y = textView;
                textView.setTextSize(1, 20.0f);
                textView.setText(kh6.M0(2131751604, null));
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(24.0f), bm.M(19.0f), bm.M(24.0f), bm.M(19.0f));
                linearLayout.addView(textView, k1f.o(-1, -2));
                hf9 hf9Var = new hf9(launchActivity, null);
                frameLayout.E = hf9Var;
                hf9Var.setLayoutManager(new ra6());
                hf9Var.setAdapter(new a40((uo4) frameLayout, launchActivity));
                hf9Var.setOnItemClickListener(new lk4(frameLayout, (byte) 1));
                linearLayout.addView(hf9Var, k1f.l(1.0f, -1, 0));
                frameLayout.addView(linearLayout, k1f.d(-1, -1.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout.d();
                frameLayout.setFitsSystemWindows(true);
                frameLayout.setWillNotDraw(false);
                a = frameLayout;
                launchActivity.v0.addView((View) frameLayout, new FrameLayout.LayoutParams(-1, -1));
                uo4 uo4Var2 = a;
                uo4Var2.a.setVisibility(0);
                fya fyaVar = new fya(new fo4(0.0f));
                fyaVar.m = nq1.l(1000.0f, 750.0f, 0.75f);
                fyaVar.b(new q20(uo4Var2, (byte) 4));
                fyaVar.h();
            } else {
                uo4Var.getClass();
                launchActivity.v0.removeView(a);
                a = null;
            }
            if (z2) {
                bna.s1 = z;
                bna.x();
            }
        }
    }
}
