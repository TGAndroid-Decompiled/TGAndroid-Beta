package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ed5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ec5 b;
    public final gd5 c;

    public ed5(gd5 gd5Var, ec5 ec5Var, byte b) {
        this.a = b;
        this.c = gd5Var;
        this.b = ec5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        gd5 gd5Var = this.c;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                gd5Var.O0 = null;
                ec5Var.F = false;
                ec5 ec5Var2 = gd5Var.F;
                if (ec5Var2 != null) {
                    if (ec5Var2.getParent() != null) {
                        gd5Var.removeView(gd5Var.F);
                        gd5Var.F.e();
                    }
                    gd5Var.F = null;
                    return;
                }
                return;
            case 1:
                gd5Var.y.e();
                gd5Var.r = null;
                ec5Var.r = false;
                if (!gd5Var.b) {
                    gd5Var.d();
                    gd5Var.E = null;
                    gd5Var.d = 0L;
                }
                if (gd5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                gd5Var.c = f;
                gd5Var.j();
                gd5Var.g(false);
                if (!gd5Var.b) {
                    gd5Var.l0.setVisibility(8);
                    gd5Var.m0.setVisibility(8);
                    gd5Var.f0.setVisibility(8);
                    gd5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ec5Var.getParent() != null) {
                    gd5Var.removeView(ec5Var);
                    ec5Var.e();
                    return;
                }
                return;
            default:
                if (ec5Var.getParent() != null) {
                    gd5Var.removeView(ec5Var);
                    ec5Var.e();
                    return;
                }
                return;
        }
    }
}
