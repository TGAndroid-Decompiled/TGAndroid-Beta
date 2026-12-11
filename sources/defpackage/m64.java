package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m64 extends AnimatorListenerAdapter {
    public final byte a;
    public final p64 b;

    public m64(p64 p64Var, byte b) {
        this.a = b;
        this.b = p64Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p64 p64Var = this.b;
        switch (b) {
            case 0:
                if (animator == p64Var.c0) {
                    p64Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == p64Var.d0) {
                    p64Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == p64Var.R) {
                    p64Var.R = null;
                    p64Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == p64Var.S) {
                    p64Var.S = null;
                    return;
                }
                return;
            default:
                if (!p64Var.n0) {
                    am.E2(p64Var.J);
                    p64Var.J = null;
                    return;
                }
                return;
        }
    }
}
