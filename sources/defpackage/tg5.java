package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vg5 b;

    public tg5(vg5 vg5Var, byte b) {
        this.a = b;
        this.b = vg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                if (vg5Var.c0 == animator) {
                    vg5Var.c0 = null;
                    vg5Var.b();
                    return;
                }
                return;
            default:
                if (vg5Var.b0 == animator) {
                    vg5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ug5 ug5Var = this.b.a0;
                if (ug5Var != null) {
                    ((rf8) ug5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
