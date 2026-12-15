package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e74 extends AnimatorListenerAdapter {
    public final byte a;
    public final h74 b;

    public e74(h74 h74Var, byte b) {
        this.a = b;
        this.b = h74Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h74 h74Var = this.b;
        switch (b) {
            case 0:
                if (animator == h74Var.c0) {
                    h74Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == h74Var.d0) {
                    h74Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == h74Var.R) {
                    h74Var.R = null;
                    h74Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == h74Var.S) {
                    h74Var.S = null;
                    return;
                }
                return;
            default:
                if (!h74Var.n0) {
                    bm.E2(h74Var.J);
                    h74Var.J = null;
                    return;
                }
                return;
        }
    }
}
