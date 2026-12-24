package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ji5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ki5 b;

    public ji5(ki5 ki5Var, byte b) {
        this.a = b;
        this.b = ki5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ki5 ki5Var = this.b;
        switch (b) {
            case 0:
                ki5Var.O0 = null;
                ki5Var.E.F = false;
                jh5 jh5Var = ki5Var.F;
                if (jh5Var != null) {
                    if (jh5Var.getParent() != null) {
                        ki5Var.removeView(ki5Var.F);
                        ki5Var.F.e();
                    }
                    ki5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                ki5Var.K0 = null;
                ki5Var.J0 = 0.0f;
                ki5Var.invalidate();
                return;
            default:
                ki5Var.C0 = null;
                ki5Var.z0 = 1.0f;
                ki5Var.s0 = 0.0f;
                ki5Var.t0 = 0.0f;
                ki5Var.invalidate();
                return;
        }
    }
}
