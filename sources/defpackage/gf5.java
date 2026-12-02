package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hf5 b;

    public gf5(hf5 hf5Var, byte b) {
        this.a = b;
        this.b = hf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hf5 hf5Var = this.b;
        switch (b) {
            case 0:
                hf5Var.O0 = null;
                hf5Var.E.F = false;
                fe5 fe5Var = hf5Var.F;
                if (fe5Var != null) {
                    if (fe5Var.getParent() != null) {
                        hf5Var.removeView(hf5Var.F);
                        hf5Var.F.e();
                    }
                    hf5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                hf5Var.K0 = null;
                hf5Var.J0 = 0.0f;
                hf5Var.invalidate();
                return;
            default:
                hf5Var.C0 = null;
                hf5Var.z0 = 1.0f;
                hf5Var.s0 = 0.0f;
                hf5Var.t0 = 0.0f;
                hf5Var.invalidate();
                return;
        }
    }
}
