package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final od5 b;

    public nd5(od5 od5Var, byte b) {
        this.a = b;
        this.b = od5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        od5 od5Var = this.b;
        switch (b) {
            case 0:
                od5Var.O0 = null;
                od5Var.E.F = false;
                mc5 mc5Var = od5Var.F;
                if (mc5Var != null) {
                    if (mc5Var.getParent() != null) {
                        od5Var.removeView(od5Var.F);
                        od5Var.F.e();
                    }
                    od5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                od5Var.K0 = null;
                od5Var.J0 = 0.0f;
                od5Var.invalidate();
                return;
            default:
                od5Var.C0 = null;
                od5Var.z0 = 1.0f;
                od5Var.s0 = 0.0f;
                od5Var.t0 = 0.0f;
                od5Var.invalidate();
                return;
        }
    }
}
