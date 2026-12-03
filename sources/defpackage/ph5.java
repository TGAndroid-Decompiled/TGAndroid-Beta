package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ph5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rh5 b;

    public ph5(rh5 rh5Var, byte b) {
        this.a = b;
        this.b = rh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh5 rh5Var = this.b;
        switch (b) {
            case 0:
                if (rh5Var.c0 == animator) {
                    rh5Var.c0 = null;
                    rh5Var.b();
                    return;
                }
                return;
            default:
                if (rh5Var.b0 == animator) {
                    rh5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                qh5 qh5Var = this.b.a0;
                if (qh5Var != null) {
                    ((lg8) qh5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
