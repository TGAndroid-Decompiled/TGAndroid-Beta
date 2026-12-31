package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ih5 extends AnimatorListenerAdapter {
    public final byte a;
    public final kh5 b;

    public ih5(kh5 kh5Var, byte b) {
        this.a = b;
        this.b = kh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kh5 kh5Var = this.b;
        switch (b) {
            case 0:
                if (kh5Var.f0 == animator) {
                    kh5Var.f0 = null;
                    kh5Var.b();
                    return;
                }
                return;
            default:
                if (kh5Var.e0 == animator) {
                    kh5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                jh5 jh5Var = this.b.d0;
                if (jh5Var != null) {
                    ((pg8) jh5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
