package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class o12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final c90 c;

    public o12(c90 c90Var, boolean z, byte b) {
        this.a = b;
        this.c = c90Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        c90 c90Var = this.c;
        switch (b) {
            case 0:
                w22 w22Var = (w22) c90Var.e;
                if (!z) {
                    w22Var.L2.setVisibility(8);
                    M = 0;
                } else {
                    w22Var.E2.setVisibility(8);
                    M = nm.M(36.0f);
                }
                for (int i = 0; i < w22Var.J1.size(); i++) {
                    ((q32) w22Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (((ValueAnimator) c90Var.b) == animator) {
                    c90Var.b = null;
                    return;
                }
                return;
            default:
                w22 w22Var2 = (w22) c90Var.e;
                w22Var2.I2 = z;
                if (!z) {
                    w22Var2.J2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                w22 w22Var = (w22) this.c.e;
                if (this.b) {
                    w22Var.L2.setAlpha(0.0f);
                    w22Var.L2.setVisibility(0);
                    int M = nm.M(36.0f);
                    for (int i = 0; i < w22Var.J1.size(); i++) {
                        ((q32) w22Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                w22Var.E2.setAlpha(0.0f);
                w22Var.E2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
