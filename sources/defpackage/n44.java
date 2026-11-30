package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n44 extends AnimatorListenerAdapter {
    public final byte a;
    public final q44 b;

    public n44(q44 q44Var, byte b) {
        this.a = b;
        this.b = q44Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q44 q44Var = this.b;
        switch (b) {
            case 0:
                if (animator == q44Var.c0) {
                    q44Var.c0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == q44Var.d0) {
                    q44Var.d0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == q44Var.R) {
                    q44Var.R = null;
                    q44Var.Q = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == q44Var.S) {
                    q44Var.S = null;
                    return;
                }
                return;
            default:
                if (!q44Var.n0) {
                    gl.C2(q44Var.J);
                    q44Var.J = null;
                    return;
                }
                return;
        }
    }
}
