package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final nj4 b;

    public hj4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                if (nj4Var.D0 == animator) {
                    nj4Var.D0 = null;
                    return;
                }
                return;
            default:
                nj4Var.W = nj4Var.e0;
                nj4Var.d0 = nj4Var.h0;
                nj4Var.a0 = nj4Var.f0;
                nj4Var.b0 = nj4Var.g0;
                nj4Var.e0 = -1;
                nj4Var.f0 = -1;
                nj4Var.g0 = -1;
                nj4Var.h0 = -1;
                return;
        }
    }
}
