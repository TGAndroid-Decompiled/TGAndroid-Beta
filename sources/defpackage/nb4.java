package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nb4 extends AnimatorListenerAdapter {
    public final pb4 a;

    public nb4(pb4 pb4Var) {
        this.a = pb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pb4 pb4Var = this.a;
        if (pb4Var.r) {
            pb4Var.d.setVisibility(4);
        } else {
            pb4Var.e.setVisibility(4);
        }
    }
}
