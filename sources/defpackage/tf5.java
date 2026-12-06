package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final te5 b;
    public final vf5 c;

    public tf5(vf5 vf5Var, te5 te5Var, byte b) {
        this.a = b;
        this.c = vf5Var;
        this.b = te5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        vf5 vf5Var = this.c;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.O0 = null;
                te5Var.F = false;
                te5 te5Var2 = vf5Var.F;
                if (te5Var2 != null) {
                    if (te5Var2.getParent() != null) {
                        vf5Var.removeView(vf5Var.F);
                        vf5Var.F.e();
                    }
                    vf5Var.F = null;
                    return;
                }
                return;
            case 1:
                vf5Var.y.e();
                vf5Var.r = null;
                te5Var.r = false;
                if (!vf5Var.b) {
                    vf5Var.d();
                    vf5Var.E = null;
                    vf5Var.d = 0L;
                }
                if (vf5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vf5Var.c = f;
                vf5Var.j();
                vf5Var.g(false);
                if (!vf5Var.b) {
                    vf5Var.l0.setVisibility(8);
                    vf5Var.m0.setVisibility(8);
                    vf5Var.f0.setVisibility(8);
                    vf5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (te5Var.getParent() != null) {
                    vf5Var.removeView(te5Var);
                    te5Var.e();
                    return;
                }
                return;
            default:
                if (te5Var.getParent() != null) {
                    vf5Var.removeView(te5Var);
                    te5Var.e();
                    return;
                }
                return;
        }
    }
}
