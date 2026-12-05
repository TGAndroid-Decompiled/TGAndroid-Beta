package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class of5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pf5 b;

    public of5(pf5 pf5Var, byte b) {
        this.a = b;
        this.b = pf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pf5 pf5Var = this.b;
        switch (b) {
            case 0:
                pf5Var.O0 = null;
                pf5Var.E.F = false;
                ne5 ne5Var = pf5Var.F;
                if (ne5Var != null) {
                    if (ne5Var.getParent() != null) {
                        pf5Var.removeView(pf5Var.F);
                        pf5Var.F.e();
                    }
                    pf5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                pf5Var.K0 = null;
                pf5Var.J0 = 0.0f;
                pf5Var.invalidate();
                return;
            default:
                pf5Var.C0 = null;
                pf5Var.z0 = 1.0f;
                pf5Var.s0 = 0.0f;
                pf5Var.t0 = 0.0f;
                pf5Var.invalidate();
                return;
        }
    }
}
