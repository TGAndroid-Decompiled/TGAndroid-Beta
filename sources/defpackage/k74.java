package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k74 extends AnimatorListenerAdapter {
    public final byte a;
    public final n74 b;

    public k74(n74 n74Var, byte b) {
        this.a = b;
        this.b = n74Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n74 n74Var = this.b;
        switch (b) {
            case 0:
                if (animator == n74Var.f0) {
                    n74Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == n74Var.g0) {
                    n74Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == n74Var.U) {
                    n74Var.U = null;
                    n74Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == n74Var.V) {
                    n74Var.V = null;
                    return;
                }
                return;
            default:
                if (!n74Var.q0) {
                    nm.F2(n74Var.M);
                    n74Var.M = null;
                    return;
                }
                return;
        }
    }
}
