package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ed5 b;

    public cc5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                ed5Var.K1.setVisibility(4);
                ed5Var.L1.setVisibility(4);
                ed5Var.J1.setVisibility(4);
                return;
            default:
                ed5Var.W1 = null;
                return;
        }
    }
}
