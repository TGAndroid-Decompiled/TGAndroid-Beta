package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final wn4 b;

    public qn4(wn4 wn4Var, byte b) {
        this.a = b;
        this.b = wn4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wn4 wn4Var = this.b;
        switch (b) {
            case 0:
                if (wn4Var.G0 == animator) {
                    wn4Var.G0 = null;
                    return;
                }
                return;
            default:
                wn4Var.c0 = wn4Var.h0;
                wn4Var.g0 = wn4Var.k0;
                wn4Var.d0 = wn4Var.i0;
                wn4Var.e0 = wn4Var.j0;
                wn4Var.h0 = -1;
                wn4Var.i0 = -1;
                wn4Var.j0 = -1;
                wn4Var.k0 = -1;
                return;
        }
    }
}
