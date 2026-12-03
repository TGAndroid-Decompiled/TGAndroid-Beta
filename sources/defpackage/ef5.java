package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ef5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ee5 b;
    public final gf5 c;

    public ef5(gf5 gf5Var, ee5 ee5Var, byte b) {
        this.a = b;
        this.c = gf5Var;
        this.b = ee5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        gf5 gf5Var = this.c;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                gf5Var.O0 = null;
                ee5Var.F = false;
                ee5 ee5Var2 = gf5Var.F;
                if (ee5Var2 != null) {
                    if (ee5Var2.getParent() != null) {
                        gf5Var.removeView(gf5Var.F);
                        gf5Var.F.e();
                    }
                    gf5Var.F = null;
                    return;
                }
                return;
            case 1:
                gf5Var.y.e();
                gf5Var.r = null;
                ee5Var.r = false;
                if (!gf5Var.b) {
                    gf5Var.d();
                    gf5Var.E = null;
                    gf5Var.d = 0L;
                }
                if (gf5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                gf5Var.c = f;
                gf5Var.j();
                gf5Var.g(false);
                if (!gf5Var.b) {
                    gf5Var.l0.setVisibility(8);
                    gf5Var.m0.setVisibility(8);
                    gf5Var.f0.setVisibility(8);
                    gf5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ee5Var.getParent() != null) {
                    gf5Var.removeView(ee5Var);
                    ee5Var.e();
                    return;
                }
                return;
            default:
                if (ee5Var.getParent() != null) {
                    gf5Var.removeView(ee5Var);
                    ee5Var.e();
                    return;
                }
                return;
        }
    }
}
