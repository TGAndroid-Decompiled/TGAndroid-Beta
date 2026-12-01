package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l54 extends AnimatorListenerAdapter {
    public final byte a;
    public final o54 b;

    public l54(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 0:
                if (animator == o54Var.c0) {
                    o54Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == o54Var.d0) {
                    o54Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == o54Var.R) {
                    o54Var.R = null;
                    o54Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == o54Var.S) {
                    o54Var.S = null;
                    return;
                }
                return;
            default:
                if (!o54Var.n0) {
                    gl.C2(o54Var.J);
                    o54Var.J = null;
                    return;
                }
                return;
        }
    }
}
