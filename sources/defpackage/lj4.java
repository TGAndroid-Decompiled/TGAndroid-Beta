package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final rj4 b;

    public lj4(rj4 rj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                if (rj4Var.D0 == animator) {
                    rj4Var.D0 = null;
                    return;
                }
                return;
            default:
                rj4Var.W = rj4Var.e0;
                rj4Var.d0 = rj4Var.h0;
                rj4Var.a0 = rj4Var.f0;
                rj4Var.b0 = rj4Var.g0;
                rj4Var.e0 = -1;
                rj4Var.f0 = -1;
                rj4Var.g0 = -1;
                rj4Var.h0 = -1;
                return;
        }
    }
}
