package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class le5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ld5 b;
    public final ne5 c;

    public le5(ne5 ne5Var, ld5 ld5Var, byte b) {
        this.a = b;
        this.c = ne5Var;
        this.b = ld5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        ne5 ne5Var = this.c;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.O0 = null;
                ld5Var.F = false;
                ld5 ld5Var2 = ne5Var.F;
                if (ld5Var2 != null) {
                    if (ld5Var2.getParent() != null) {
                        ne5Var.removeView(ne5Var.F);
                        ne5Var.F.e();
                    }
                    ne5Var.F = null;
                    return;
                }
                return;
            case 1:
                ne5Var.y.e();
                ne5Var.r = null;
                ld5Var.r = false;
                if (!ne5Var.b) {
                    ne5Var.d();
                    ne5Var.E = null;
                    ne5Var.d = 0L;
                }
                if (ne5Var.b) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ne5Var.c = f;
                ne5Var.j();
                ne5Var.g(false);
                if (!ne5Var.b) {
                    ne5Var.l0.setVisibility(8);
                    ne5Var.m0.setVisibility(8);
                    ne5Var.f0.setVisibility(8);
                    ne5Var.g0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ld5Var.getParent() != null) {
                    ne5Var.removeView(ld5Var);
                    ld5Var.e();
                    return;
                }
                return;
            default:
                if (ld5Var.getParent() != null) {
                    ne5Var.removeView(ld5Var);
                    ld5Var.e();
                    return;
                }
                return;
        }
    }
}
