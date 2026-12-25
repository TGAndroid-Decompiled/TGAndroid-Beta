package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class to4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ap4 b;

    public to4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                if (ap4Var.G0 == animator) {
                    ap4Var.G0 = null;
                    return;
                }
                return;
            default:
                ap4Var.c0 = ap4Var.h0;
                ap4Var.g0 = ap4Var.k0;
                ap4Var.d0 = ap4Var.i0;
                ap4Var.e0 = ap4Var.j0;
                ap4Var.h0 = -1;
                ap4Var.i0 = -1;
                ap4Var.j0 = -1;
                ap4Var.k0 = -1;
                return;
        }
    }
}
