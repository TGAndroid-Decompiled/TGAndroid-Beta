package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ea4 extends AnimatorListenerAdapter {
    public final ga4 a;

    public ea4(ga4 ga4Var) {
        this.a = ga4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ga4 ga4Var = this.a;
        an8 an8Var = ga4Var.n;
        TextView textView = ga4Var.h;
        jy8 jy8Var = ga4Var.f;
        if (ga4Var.x) {
            jy8Var.setVisibility(4);
            textView.setVisibility(4);
            an8Var.setVisibility(0);
            return;
        }
        if (ga4Var.w) {
            jy8Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        an8Var.setVisibility(8);
    }
}
