package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ij5 b;

    public gj5(ij5 ij5Var, byte b) {
        this.a = b;
        this.b = ij5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ij5 ij5Var = this.b;
        switch (b) {
            case 0:
                if (ij5Var.c0 == animator) {
                    ij5Var.c0 = null;
                    ij5Var.b();
                    return;
                }
                return;
            default:
                if (ij5Var.b0 == animator) {
                    ij5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                hj5 hj5Var = this.b.a0;
                if (hj5Var != null) {
                    ((vi8) hj5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
