package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d74 extends AnimatorListenerAdapter {
    public final byte a;
    public final g74 b;

    public d74(g74 g74Var, byte b) {
        this.a = b;
        this.b = g74Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g74 g74Var = this.b;
        switch (b) {
            case 0:
                if (animator == g74Var.c0) {
                    g74Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == g74Var.d0) {
                    g74Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == g74Var.R) {
                    g74Var.R = null;
                    g74Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == g74Var.S) {
                    g74Var.S = null;
                    return;
                }
                return;
            default:
                if (!g74Var.n0) {
                    bm.E2(g74Var.J);
                    g74Var.J = null;
                    return;
                }
                return;
        }
    }
}
