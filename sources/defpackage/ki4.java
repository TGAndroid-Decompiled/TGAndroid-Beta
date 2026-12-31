package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ki4 extends AnimatorListenerAdapter {
    public final byte a;
    public final qi4 b;

    public ki4(qi4 qi4Var, byte b) {
        this.a = b;
        this.b = qi4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qi4 qi4Var = this.b;
        switch (b) {
            case 0:
                if (qi4Var.G0 == animator) {
                    qi4Var.G0 = null;
                    return;
                }
                return;
            default:
                qi4Var.c0 = qi4Var.h0;
                qi4Var.g0 = qi4Var.k0;
                qi4Var.d0 = qi4Var.i0;
                qi4Var.e0 = qi4Var.j0;
                qi4Var.h0 = -1;
                qi4Var.i0 = -1;
                qi4Var.j0 = -1;
                qi4Var.k0 = -1;
                return;
        }
    }
}
