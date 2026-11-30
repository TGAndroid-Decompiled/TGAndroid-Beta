package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o94 extends AnimatorListenerAdapter {
    public final q94 a;

    public o94(q94 q94Var) {
        this.a = q94Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        q94 q94Var = this.a;
        if (q94Var.r) {
            q94Var.d.setVisibility(4);
        } else {
            q94Var.e.setVisibility(4);
        }
    }
}
