package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a58 extends AnimatorListenerAdapter {
    public final byte a;
    public final gd9 b;

    public a58(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(gd9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                gd9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                gd9Var.R = null;
                gd9Var.o0 = 0.0f;
                gd9Var.m0 = null;
                gd9Var.invalidate();
                return;
        }
    }
}
