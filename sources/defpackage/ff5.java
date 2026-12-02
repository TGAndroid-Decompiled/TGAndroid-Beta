package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ff5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fe5 b;
    public final hf5 c;

    public ff5(hf5 hf5Var, fe5 fe5Var, byte b) {
        this.a = b;
        this.c = hf5Var;
        this.b = fe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        hf5 hf5Var = this.c;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                hf5Var.O0 = null;
                fe5Var.F = false;
                fe5 fe5Var2 = hf5Var.F;
                if (fe5Var2 != null) {
                    if (fe5Var2.getParent() != null) {
                        hf5Var.removeView(hf5Var.F);
                        hf5Var.F.e();
                    }
                    hf5Var.F = null;
                    return;
                }
                return;
            case 1:
                hf5Var.y.e();
                hf5Var.r = null;
                fe5Var.r = false;
                if (!hf5Var.b) {
                    hf5Var.d();
                    hf5Var.E = null;
                    hf5Var.d = 0L;
                }
                if (hf5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hf5Var.c = f;
                hf5Var.j();
                hf5Var.g(false);
                if (!hf5Var.b) {
                    hf5Var.l0.setVisibility(8);
                    hf5Var.m0.setVisibility(8);
                    hf5Var.f0.setVisibility(8);
                    hf5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (fe5Var.getParent() != null) {
                    hf5Var.removeView(fe5Var);
                    fe5Var.e();
                    return;
                }
                return;
            default:
                if (fe5Var.getParent() != null) {
                    hf5Var.removeView(fe5Var);
                    fe5Var.e();
                    return;
                }
                return;
        }
    }
}
