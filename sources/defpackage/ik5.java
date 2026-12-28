package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ik5 extends AnimatorListenerAdapter {
    public final byte a;
    public final kk5 b;

    public ik5(kk5 kk5Var, byte b) {
        this.a = b;
        this.b = kk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kk5 kk5Var = this.b;
        switch (b) {
            case 0:
                if (kk5Var.f0 == animator) {
                    kk5Var.f0 = null;
                    kk5Var.b();
                    return;
                }
                return;
            default:
                if (kk5Var.e0 == animator) {
                    kk5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                jk5 jk5Var = this.b.d0;
                if (jk5Var != null) {
                    ((sj8) jk5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
