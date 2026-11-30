package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q94 extends AnimatorListenerAdapter {
    public final s94 a;

    public q94(s94 s94Var) {
        this.a = s94Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        s94 s94Var = this.a;
        if (s94Var.r) {
            s94Var.d.setVisibility(4);
        } else {
            s94Var.e.setVisibility(4);
        }
    }
}
