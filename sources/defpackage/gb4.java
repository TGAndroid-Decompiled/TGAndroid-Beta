package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gb4 extends AnimatorListenerAdapter {
    public final byte a;
    public final jb4 b;

    public gb4(jb4 jb4Var, byte b) {
        this.a = b;
        this.b = jb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jb4 jb4Var = this.b;
        switch (b) {
            case 0:
                if (animator == jb4Var.f0) {
                    jb4Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == jb4Var.g0) {
                    jb4Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == jb4Var.U) {
                    jb4Var.U = null;
                    jb4Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == jb4Var.V) {
                    jb4Var.V = null;
                    return;
                }
                return;
            default:
                if (!jb4Var.q0) {
                    cn.F2(jb4Var.M);
                    jb4Var.M = null;
                    return;
                }
                return;
        }
    }
}
