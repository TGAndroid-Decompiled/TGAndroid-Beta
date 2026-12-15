package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ik5 b;

    public gk5(ik5 ik5Var, byte b) {
        this.a = b;
        this.b = ik5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ik5 ik5Var = this.b;
        switch (b) {
            case 0:
                if (ik5Var.c0 == animator) {
                    ik5Var.c0 = null;
                    ik5Var.b();
                    return;
                }
                return;
            default:
                if (ik5Var.b0 == animator) {
                    ik5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                hk5 hk5Var = this.b.a0;
                if (hk5Var != null) {
                    ((ck8) hk5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
