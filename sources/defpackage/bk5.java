package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final dk5 b;

    public bk5(dk5 dk5Var, byte b) {
        this.a = b;
        this.b = dk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dk5 dk5Var = this.b;
        switch (b) {
            case 0:
                if (dk5Var.c0 == animator) {
                    dk5Var.c0 = null;
                    dk5Var.b();
                    return;
                }
                return;
            default:
                if (dk5Var.b0 == animator) {
                    dk5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ck5 ck5Var = this.b.a0;
                if (ck5Var != null) {
                    ((wj8) ck5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
