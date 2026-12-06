package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k64 extends AnimatorListenerAdapter {
    public final byte a;
    public final n64 b;

    public k64(n64 n64Var, byte b) {
        this.a = b;
        this.b = n64Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n64 n64Var = this.b;
        switch (b) {
            case 0:
                if (animator == n64Var.c0) {
                    n64Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == n64Var.d0) {
                    n64Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == n64Var.R) {
                    n64Var.R = null;
                    n64Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == n64Var.S) {
                    n64Var.S = null;
                    return;
                }
                return;
            default:
                if (!n64Var.n0) {
                    ul.D2(n64Var.J);
                    n64Var.J = null;
                    return;
                }
                return;
        }
    }
}
