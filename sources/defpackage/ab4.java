package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ab4 extends AnimatorListenerAdapter {
    public final byte a;
    public final db4 b;

    public ab4(db4 db4Var, byte b) {
        this.a = b;
        this.b = db4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db4 db4Var = this.b;
        switch (b) {
            case 0:
                if (animator == db4Var.f0) {
                    db4Var.f0 = null;
                    return;
                }
                return;
            case 1:
                if (animator == db4Var.g0) {
                    db4Var.g0 = null;
                    return;
                }
                return;
            case 2:
                if (animator == db4Var.U) {
                    db4Var.U = null;
                    db4Var.T = 0.0f;
                    return;
                }
                return;
            case 3:
                if (animator == db4Var.V) {
                    db4Var.V = null;
                    return;
                }
                return;
            default:
                if (!db4Var.q0) {
                    an.F2(db4Var.M);
                    db4Var.M = null;
                    return;
                }
                return;
        }
    }
}
