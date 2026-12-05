package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g64 extends AnimatorListenerAdapter {
    public final byte a;
    public final j64 b;

    public g64(j64 j64Var, byte b) {
        this.a = b;
        this.b = j64Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j64 j64Var = this.b;
        switch (b) {
            case 0:
                if (animator == j64Var.c0) {
                    j64Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == j64Var.d0) {
                    j64Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == j64Var.R) {
                    j64Var.R = null;
                    j64Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == j64Var.S) {
                    j64Var.S = null;
                    return;
                }
                return;
            default:
                if (!j64Var.n0) {
                    pl.D2(j64Var.J);
                    j64Var.J = null;
                    return;
                }
                return;
        }
    }
}
