package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fq5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hq5 b;

    public fq5(hq5 hq5Var, byte b) {
        this.a = b;
        this.b = hq5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hq5 hq5Var = this.b;
        switch (b) {
            case 0:
                if (hq5Var.f0 == animator) {
                    hq5Var.f0 = null;
                    hq5Var.b();
                    return;
                }
                return;
            default:
                if (hq5Var.e0 == animator) {
                    hq5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                gq5 gq5Var = this.b.d0;
                if (gq5Var != null) {
                    ((gs8) gq5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
