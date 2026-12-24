package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b74 extends AnimatorListenerAdapter {
    public final byte a;
    public final e74 b;

    public b74(e74 e74Var, byte b) {
        this.a = b;
        this.b = e74Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e74 e74Var = this.b;
        switch (b) {
            case 0:
                if (animator == e74Var.c0) {
                    e74Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == e74Var.d0) {
                    e74Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == e74Var.R) {
                    e74Var.R = null;
                    e74Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == e74Var.S) {
                    e74Var.S = null;
                    return;
                }
                return;
            default:
                if (!e74Var.n0) {
                    bm.F2(e74Var.J);
                    e74Var.J = null;
                    return;
                }
                return;
        }
    }
}
