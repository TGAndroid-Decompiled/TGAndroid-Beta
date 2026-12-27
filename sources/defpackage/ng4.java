package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ng4 extends AnimatorListenerAdapter {
    public final pg4 a;

    public ng4(pg4 pg4Var) {
        this.a = pg4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pg4 pg4Var = this.a;
        if (pg4Var.r) {
            pg4Var.d.setVisibility(4);
        } else {
            pg4Var.e.setVisibility(4);
        }
    }
}
