package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ai4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gi4 b;

    public ai4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                if (gi4Var.D0 == animator) {
                    gi4Var.D0 = null;
                    return;
                }
                return;
            default:
                gi4Var.W = gi4Var.e0;
                gi4Var.d0 = gi4Var.h0;
                gi4Var.a0 = gi4Var.f0;
                gi4Var.b0 = gi4Var.g0;
                gi4Var.e0 = -1;
                gi4Var.f0 = -1;
                gi4Var.g0 = -1;
                gi4Var.h0 = -1;
                return;
        }
    }
}
