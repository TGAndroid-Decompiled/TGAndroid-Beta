package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bl4 b;

    public uk4(bl4 bl4Var, byte b) {
        this.a = b;
        this.b = bl4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bl4 bl4Var = this.b;
        switch (b) {
            case 0:
                if (bl4Var.G0 == animator) {
                    bl4Var.G0 = null;
                    return;
                }
                return;
            default:
                bl4Var.c0 = bl4Var.h0;
                bl4Var.g0 = bl4Var.k0;
                bl4Var.d0 = bl4Var.i0;
                bl4Var.e0 = bl4Var.j0;
                bl4Var.h0 = -1;
                bl4Var.i0 = -1;
                bl4Var.j0 = -1;
                bl4Var.k0 = -1;
                return;
        }
    }
}
