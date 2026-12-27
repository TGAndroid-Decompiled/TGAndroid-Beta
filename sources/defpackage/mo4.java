package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final so4 b;

    public mo4(so4 so4Var, byte b) {
        this.a = b;
        this.b = so4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        so4 so4Var = this.b;
        switch (b) {
            case 0:
                if (so4Var.G0 == animator) {
                    so4Var.G0 = null;
                    return;
                }
                return;
            default:
                so4Var.c0 = so4Var.h0;
                so4Var.g0 = so4Var.k0;
                so4Var.d0 = so4Var.i0;
                so4Var.e0 = so4Var.j0;
                so4Var.h0 = -1;
                so4Var.i0 = -1;
                so4Var.j0 = -1;
                so4Var.k0 = -1;
                return;
        }
    }
}
