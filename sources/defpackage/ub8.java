package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ub8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hk9 b;

    public ub8(hk9 hk9Var, byte b) {
        this.a = b;
        this.b = hk9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hk9 hk9Var = this.b;
        switch (b) {
            case 0:
                cm.E2(hk9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                hk9Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                hk9Var.U = null;
                hk9Var.r0 = 0.0f;
                hk9Var.p0 = null;
                hk9Var.invalidate();
                return;
        }
    }
}
