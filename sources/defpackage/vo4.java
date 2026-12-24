package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bp4 b;

    public vo4(bp4 bp4Var, byte b) {
        this.a = b;
        this.b = bp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bp4 bp4Var = this.b;
        switch (b) {
            case 0:
                if (bp4Var.G0 == animator) {
                    bp4Var.G0 = null;
                    return;
                }
                return;
            default:
                bp4Var.c0 = bp4Var.h0;
                bp4Var.g0 = bp4Var.k0;
                bp4Var.d0 = bp4Var.i0;
                bp4Var.e0 = bp4Var.j0;
                bp4Var.h0 = -1;
                bp4Var.i0 = -1;
                bp4Var.j0 = -1;
                bp4Var.k0 = -1;
                return;
        }
    }
}
