package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bq5 extends AnimatorListenerAdapter {
    public final byte a;
    public final dq5 b;

    public bq5(dq5 dq5Var, byte b) {
        this.a = b;
        this.b = dq5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dq5 dq5Var = this.b;
        switch (b) {
            case 0:
                if (dq5Var.f0 == animator) {
                    dq5Var.f0 = null;
                    dq5Var.b();
                    return;
                }
                return;
            default:
                if (dq5Var.e0 == animator) {
                    dq5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                cq5 cq5Var = this.b.d0;
                if (cq5Var != null) {
                    ((gr8) cq5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
