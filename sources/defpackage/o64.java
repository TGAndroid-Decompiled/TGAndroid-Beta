package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o64 extends AnimatorListenerAdapter {
    public final byte a;
    public final r64 b;

    public o64(r64 r64Var, byte b) {
        this.a = b;
        this.b = r64Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r64 r64Var = this.b;
        switch (b) {
            case 0:
                if (animator == r64Var.c0) {
                    r64Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == r64Var.d0) {
                    r64Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == r64Var.R) {
                    r64Var.R = null;
                    r64Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == r64Var.S) {
                    r64Var.S = null;
                    return;
                }
                return;
            default:
                if (!r64Var.n0) {
                    bm.E2(r64Var.J);
                    r64Var.J = null;
                    return;
                }
                return;
        }
    }
}
