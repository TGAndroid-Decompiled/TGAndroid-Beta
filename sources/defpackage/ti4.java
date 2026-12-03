package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ti4 extends AnimatorListenerAdapter {
    public final byte a;
    public final zi4 b;

    public ti4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                if (zi4Var.D0 == animator) {
                    zi4Var.D0 = null;
                    return;
                }
                return;
            default:
                zi4Var.W = zi4Var.e0;
                zi4Var.d0 = zi4Var.h0;
                zi4Var.a0 = zi4Var.f0;
                zi4Var.b0 = zi4Var.g0;
                zi4Var.e0 = -1;
                zi4Var.f0 = -1;
                zi4Var.g0 = -1;
                zi4Var.h0 = -1;
                return;
        }
    }
}
