package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ui4 extends AnimatorListenerAdapter {
    public final byte a;
    public final aj4 b;

    public ui4(aj4 aj4Var, byte b) {
        this.a = b;
        this.b = aj4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aj4 aj4Var = this.b;
        switch (b) {
            case 0:
                if (aj4Var.D0 == animator) {
                    aj4Var.D0 = null;
                    return;
                }
                return;
            default:
                aj4Var.W = aj4Var.e0;
                aj4Var.d0 = aj4Var.h0;
                aj4Var.a0 = aj4Var.f0;
                aj4Var.b0 = aj4Var.g0;
                aj4Var.e0 = -1;
                aj4Var.f0 = -1;
                aj4Var.g0 = -1;
                aj4Var.h0 = -1;
                return;
        }
    }
}
