package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jj5 b;

    public hj5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 0:
                if (jj5Var.c0 == animator) {
                    jj5Var.c0 = null;
                    jj5Var.b();
                    return;
                }
                return;
            default:
                if (jj5Var.b0 == animator) {
                    jj5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ij5 ij5Var = this.b.a0;
                if (ij5Var != null) {
                    ((ej8) ij5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
