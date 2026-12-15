package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ek5 extends AnimatorListenerAdapter {
    public final byte a;
    public final gk5 b;

    public ek5(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                if (gk5Var.c0 == animator) {
                    gk5Var.c0 = null;
                    gk5Var.b();
                    return;
                }
                return;
            default:
                if (gk5Var.b0 == animator) {
                    gk5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                fk5 fk5Var = this.b.a0;
                if (fk5Var != null) {
                    ((ak8) fk5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
