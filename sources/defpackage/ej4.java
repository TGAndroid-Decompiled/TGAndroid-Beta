package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ej4 extends AnimatorListenerAdapter {
    public final byte a;
    public final kj4 b;

    public ej4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                if (kj4Var.D0 == animator) {
                    kj4Var.D0 = null;
                    return;
                }
                return;
            default:
                kj4Var.W = kj4Var.e0;
                kj4Var.d0 = kj4Var.h0;
                kj4Var.a0 = kj4Var.f0;
                kj4Var.b0 = kj4Var.g0;
                kj4Var.e0 = -1;
                kj4Var.f0 = -1;
                kj4Var.g0 = -1;
                kj4Var.h0 = -1;
                return;
        }
    }
}
