package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eh4 extends AnimatorListenerAdapter {
    public final byte a;
    public final kh4 b;

    public eh4(kh4 kh4Var, byte b) {
        this.a = b;
        this.b = kh4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kh4 kh4Var = this.b;
        switch (b) {
            case 0:
                if (kh4Var.D0 == animator) {
                    kh4Var.D0 = null;
                    return;
                }
                return;
            default:
                kh4Var.W = kh4Var.e0;
                kh4Var.d0 = kh4Var.h0;
                kh4Var.a0 = kh4Var.f0;
                kh4Var.b0 = kh4Var.g0;
                kh4Var.e0 = -1;
                kh4Var.f0 = -1;
                kh4Var.g0 = -1;
                kh4Var.h0 = -1;
                return;
        }
    }
}
