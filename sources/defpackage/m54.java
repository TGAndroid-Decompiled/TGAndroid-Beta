package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m54 extends AnimatorListenerAdapter {
    public final byte a;
    public final p54 b;

    public m54(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                if (animator == p54Var.f0) {
                    p54Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == p54Var.g0) {
                    p54Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == p54Var.U) {
                    p54Var.U = null;
                    p54Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == p54Var.V) {
                    p54Var.V = null;
                    return;
                }
                return;
            default:
                if (!p54Var.q0) {
                    pm.F2(p54Var.M);
                    p54Var.M = null;
                    return;
                }
                return;
        }
    }
}
