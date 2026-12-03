package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ff5 extends AnimatorListenerAdapter {
    public final byte a;
    public final gf5 b;

    public ff5(gf5 gf5Var, byte b) {
        this.a = b;
        this.b = gf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gf5 gf5Var = this.b;
        switch (b) {
            case 0:
                gf5Var.O0 = null;
                gf5Var.E.F = false;
                ee5 ee5Var = gf5Var.F;
                if (ee5Var != null) {
                    if (ee5Var.getParent() != null) {
                        gf5Var.removeView(gf5Var.F);
                        gf5Var.F.e();
                    }
                    gf5Var.F = null;
                    return;
                }
                return;
            case 1:
                super.onAnimationEnd(animator);
                gf5Var.K0 = null;
                gf5Var.J0 = 0.0f;
                gf5Var.invalidate();
                return;
            default:
                gf5Var.C0 = null;
                gf5Var.z0 = 1.0f;
                gf5Var.s0 = 0.0f;
                gf5Var.t0 = 0.0f;
                gf5Var.invalidate();
                return;
        }
    }
}
