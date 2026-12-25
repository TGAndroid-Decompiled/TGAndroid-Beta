package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eb4 extends AnimatorListenerAdapter {
    public final byte a;
    public final hb4 b;

    public eb4(hb4 hb4Var, byte b) {
        this.a = b;
        this.b = hb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hb4 hb4Var = this.b;
        switch (b) {
            case 0:
                if (animator == hb4Var.f0) {
                    hb4Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == hb4Var.g0) {
                    hb4Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == hb4Var.U) {
                    hb4Var.U = null;
                    hb4Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == hb4Var.V) {
                    hb4Var.V = null;
                    return;
                }
                return;
            default:
                if (!hb4Var.q0) {
                    cn.F2(hb4Var.M);
                    hb4Var.M = null;
                    return;
                }
                return;
        }
    }
}
