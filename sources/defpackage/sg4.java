package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sg4 extends AnimatorListenerAdapter {
    public final ug4 a;

    public sg4(ug4 ug4Var) {
        this.a = ug4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ug4 ug4Var = this.a;
        if (ug4Var.r) {
            ug4Var.d.setVisibility(4);
        } else {
            ug4Var.e.setVisibility(4);
        }
    }
}
