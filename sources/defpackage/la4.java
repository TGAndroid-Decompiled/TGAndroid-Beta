package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class la4 extends AnimatorListenerAdapter {
    public final na4 a;

    public la4(na4 na4Var) {
        this.a = na4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        na4 na4Var = this.a;
        if (na4Var.r) {
            na4Var.d.setVisibility(4);
        } else {
            na4Var.e.setVisibility(4);
        }
    }
}
