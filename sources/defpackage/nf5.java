package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pf5 b;

    public nf5(pf5 pf5Var, byte b) {
        this.a = b;
        this.b = pf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pf5 pf5Var = this.b;
        switch (b) {
            case 0:
                if (pf5Var.c0 == animator) {
                    pf5Var.c0 = null;
                    pf5Var.b();
                    return;
                }
                return;
            default:
                if (pf5Var.b0 == animator) {
                    pf5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                of5 of5Var = this.b.a0;
                if (of5Var != null) {
                    ((sd8) of5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
