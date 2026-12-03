package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o18 extends AnimatorListenerAdapter {
    public final byte a;
    public final s99 b;

    public o18(s99 s99Var, byte b) {
        this.a = b;
        this.b = s99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s99 s99Var = this.b;
        switch (b) {
            case 0:
                pl.D2(s99Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                s99Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                s99Var.R = null;
                s99Var.o0 = 0.0f;
                s99Var.m0 = null;
                s99Var.invalidate();
                return;
        }
    }
}
