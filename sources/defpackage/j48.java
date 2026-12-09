package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j48 extends AnimatorListenerAdapter {
    public final byte a;
    public final nc9 b;

    public j48(nc9 nc9Var, byte b) {
        this.a = b;
        this.b = nc9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nc9 nc9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(nc9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                nc9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                nc9Var.R = null;
                nc9Var.o0 = 0.0f;
                nc9Var.m0 = null;
                nc9Var.invalidate();
                return;
        }
    }
}
