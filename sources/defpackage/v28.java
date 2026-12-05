package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v28 extends AnimatorListenerAdapter {
    public final byte a;
    public final za9 b;

    public v28(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        za9 za9Var = this.b;
        switch (b) {
            case 0:
                pl.D2(za9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                za9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                za9Var.R = null;
                za9Var.o0 = 0.0f;
                za9Var.m0 = null;
                za9Var.invalidate();
                return;
        }
    }
}
