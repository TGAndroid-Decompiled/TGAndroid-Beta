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
                if (animator == p54Var.c0) {
                    p54Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == p54Var.d0) {
                    p54Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == p54Var.R) {
                    p54Var.R = null;
                    p54Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == p54Var.S) {
                    p54Var.S = null;
                    return;
                }
                return;
            default:
                if (!p54Var.n0) {
                    gl.C2(p54Var.J);
                    p54Var.J = null;
                    return;
                }
                return;
        }
    }
}
