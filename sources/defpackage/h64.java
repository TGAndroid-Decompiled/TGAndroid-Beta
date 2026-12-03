package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h64 extends AnimatorListenerAdapter {
    public final byte a;
    public final k64 b;

    public h64(k64 k64Var, byte b) {
        this.a = b;
        this.b = k64Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k64 k64Var = this.b;
        switch (b) {
            case 0:
                if (animator == k64Var.c0) {
                    k64Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == k64Var.d0) {
                    k64Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == k64Var.R) {
                    k64Var.R = null;
                    k64Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == k64Var.S) {
                    k64Var.S = null;
                    return;
                }
                return;
            default:
                if (!k64Var.n0) {
                    pl.D2(k64Var.J);
                    k64Var.J = null;
                    return;
                }
                return;
        }
    }
}
