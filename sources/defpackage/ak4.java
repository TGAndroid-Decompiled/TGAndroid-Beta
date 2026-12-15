package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ak4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gk4 b;

    public ak4(gk4 gk4Var, byte b) {
        this.a = b;
        this.b = gk4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk4 gk4Var = this.b;
        switch (b) {
            case 0:
                if (gk4Var.D0 == animator) {
                    gk4Var.D0 = null;
                    return;
                }
                return;
            default:
                gk4Var.W = gk4Var.e0;
                gk4Var.d0 = gk4Var.h0;
                gk4Var.a0 = gk4Var.f0;
                gk4Var.b0 = gk4Var.g0;
                gk4Var.e0 = -1;
                gk4Var.f0 = -1;
                gk4Var.g0 = -1;
                gk4Var.h0 = -1;
                return;
        }
    }
}
