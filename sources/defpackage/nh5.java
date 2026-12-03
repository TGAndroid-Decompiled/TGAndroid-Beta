package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ph5 b;

    public nh5(ph5 ph5Var, byte b) {
        this.a = b;
        this.b = ph5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ph5 ph5Var = this.b;
        switch (b) {
            case 0:
                if (ph5Var.c0 == animator) {
                    ph5Var.c0 = null;
                    ph5Var.b();
                    return;
                }
                return;
            default:
                if (ph5Var.b0 == animator) {
                    ph5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                oh5 oh5Var = this.b.a0;
                if (oh5Var != null) {
                    ((kg8) oh5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
