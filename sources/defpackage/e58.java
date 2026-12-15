package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e58 extends AnimatorListenerAdapter {
    public final byte a;
    public final kd9 b;

    public e58(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kd9 kd9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(kd9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                kd9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                kd9Var.R = null;
                kd9Var.o0 = 0.0f;
                kd9Var.m0 = null;
                kd9Var.invalidate();
                return;
        }
    }
}
