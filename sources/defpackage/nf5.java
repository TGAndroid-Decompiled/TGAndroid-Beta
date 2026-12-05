package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ne5 b;
    public final pf5 c;

    public nf5(pf5 pf5Var, ne5 ne5Var, byte b) {
        this.a = b;
        this.c = pf5Var;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        pf5 pf5Var = this.c;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                pf5Var.O0 = null;
                ne5Var.F = false;
                ne5 ne5Var2 = pf5Var.F;
                if (ne5Var2 != null) {
                    if (ne5Var2.getParent() != null) {
                        pf5Var.removeView(pf5Var.F);
                        pf5Var.F.e();
                    }
                    pf5Var.F = null;
                    return;
                }
                return;
            case 1:
                pf5Var.y.e();
                pf5Var.r = null;
                ne5Var.r = false;
                if (!pf5Var.b) {
                    pf5Var.d();
                    pf5Var.E = null;
                    pf5Var.d = 0L;
                }
                if (pf5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                pf5Var.c = f;
                pf5Var.j();
                pf5Var.g(false);
                if (!pf5Var.b) {
                    pf5Var.l0.setVisibility(8);
                    pf5Var.m0.setVisibility(8);
                    pf5Var.f0.setVisibility(8);
                    pf5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ne5Var.getParent() != null) {
                    pf5Var.removeView(ne5Var);
                    ne5Var.e();
                    return;
                }
                return;
            default:
                if (ne5Var.getParent() != null) {
                    pf5Var.removeView(ne5Var);
                    ne5Var.e();
                    return;
                }
                return;
        }
    }
}
