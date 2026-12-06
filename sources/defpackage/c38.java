package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c38 extends AnimatorListenerAdapter {
    public final byte a;
    public final ib9 b;

    public c38(ib9 ib9Var, byte b) {
        this.a = b;
        this.b = ib9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ib9 ib9Var = this.b;
        switch (b) {
            case 0:
                ul.D2(ib9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ib9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                ib9Var.R = null;
                ib9Var.o0 = 0.0f;
                ib9Var.m0 = null;
                ib9Var.invalidate();
                return;
        }
    }
}
