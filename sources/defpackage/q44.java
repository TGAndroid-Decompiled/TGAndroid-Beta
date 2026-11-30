package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q44 extends AnimatorListenerAdapter {
    public final byte a;
    public final t44 b;

    public q44(t44 t44Var, byte b) {
        this.a = b;
        this.b = t44Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t44 t44Var = this.b;
        switch (b) {
            case 0:
                if (animator == t44Var.c0) {
                    t44Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == t44Var.d0) {
                    t44Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == t44Var.R) {
                    t44Var.R = null;
                    t44Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == t44Var.S) {
                    t44Var.S = null;
                    return;
                }
                return;
            default:
                if (!t44Var.n0) {
                    hl.C2(t44Var.J);
                    t44Var.J = null;
                    return;
                }
                return;
        }
    }
}
