package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l74 extends AnimatorListenerAdapter {
    public final byte a;
    public final o74 b;

    public l74(o74 o74Var, byte b) {
        this.a = b;
        this.b = o74Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o74 o74Var = this.b;
        switch (b) {
            case 0:
                if (animator == o74Var.f0) {
                    o74Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == o74Var.g0) {
                    o74Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == o74Var.U) {
                    o74Var.U = null;
                    o74Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == o74Var.V) {
                    o74Var.V = null;
                    return;
                }
                return;
            default:
                if (!o74Var.q0) {
                    nm.F2(o74Var.M);
                    o74Var.M = null;
                    return;
                }
                return;
        }
    }
}
