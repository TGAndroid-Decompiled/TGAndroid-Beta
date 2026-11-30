package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ch4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ih4 b;

    public ch4(ih4 ih4Var, byte b) {
        this.a = b;
        this.b = ih4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ih4 ih4Var = this.b;
        switch (b) {
            case 0:
                if (ih4Var.D0 == animator) {
                    ih4Var.D0 = null;
                    return;
                }
                return;
            default:
                ih4Var.W = ih4Var.e0;
                ih4Var.d0 = ih4Var.h0;
                ih4Var.a0 = ih4Var.f0;
                ih4Var.b0 = ih4Var.g0;
                ih4Var.e0 = -1;
                ih4Var.f0 = -1;
                ih4Var.g0 = -1;
                ih4Var.h0 = -1;
                return;
        }
    }
}
