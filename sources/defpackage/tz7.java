package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tz7 extends AnimatorListenerAdapter {
    public final byte a;
    public final w79 b;

    public tz7(w79 w79Var, byte b) {
        this.a = b;
        this.b = w79Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w79 w79Var = this.b;
        switch (b) {
            case 0:
                hl.C2(w79Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                w79Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                w79Var.R = null;
                w79Var.o0 = 0.0f;
                w79Var.m0 = null;
                w79Var.invalidate();
                return;
        }
    }
}
