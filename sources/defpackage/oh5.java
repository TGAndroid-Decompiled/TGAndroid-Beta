package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final qh5 b;

    public oh5(qh5 qh5Var, byte b) {
        this.a = b;
        this.b = qh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qh5 qh5Var = this.b;
        switch (b) {
            case 0:
                if (qh5Var.c0 == animator) {
                    qh5Var.c0 = null;
                    qh5Var.b();
                    return;
                }
                return;
            default:
                if (qh5Var.b0 == animator) {
                    qh5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ph5 ph5Var = this.b.a0;
                if (ph5Var != null) {
                    ((lg8) ph5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
