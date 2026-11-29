package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final gd5 b;

    public fd5(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                gd5Var.O0 = null;
                gd5Var.E.F = false;
                ec5 ec5Var = gd5Var.F;
                if (ec5Var != null) {
                    if (ec5Var.getParent() != null) {
                        gd5Var.removeView(gd5Var.F);
                        gd5Var.F.e();
                    }
                    gd5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                gd5Var.K0 = null;
                gd5Var.J0 = 0.0f;
                gd5Var.invalidate();
                return;
            default:
                gd5Var.C0 = null;
                gd5Var.z0 = 1.0f;
                gd5Var.s0 = 0.0f;
                gd5Var.t0 = 0.0f;
                gd5Var.invalidate();
                return;
        }
    }
}
