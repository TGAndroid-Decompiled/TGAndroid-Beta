package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class mf4 extends AnimatorListenerAdapter {
    public final of4 a;

    public mf4(of4 of4Var) {
        this.a = of4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        of4 of4Var = this.a;
        d09 d09Var = of4Var.n;
        TextView textView = of4Var.h;
        ub9 ub9Var = of4Var.f;
        if (of4Var.x) {
            ub9Var.setVisibility(4);
            textView.setVisibility(4);
            d09Var.setVisibility(0);
            return;
        }
        if (of4Var.w) {
            ub9Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        d09Var.setVisibility(8);
    }
}
