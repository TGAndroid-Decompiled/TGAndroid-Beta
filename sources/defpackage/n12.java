package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class n12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final c90 c;

    public n12(c90 c90Var, boolean z, byte b) {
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
                v22 v22Var = (v22) c90Var.e;
                if (!z) {
                    v22Var.L2.setVisibility(8);
                    M = 0;
                } else {
                    v22Var.E2.setVisibility(8);
                    M = nm.M(36.0f);
                }
                for (int i = 0; i < v22Var.J1.size(); i++) {
                    ((p32) v22Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (((ValueAnimator) c90Var.b) == animator) {
                    c90Var.b = null;
                    return;
                }
                return;
            default:
                v22 v22Var2 = (v22) c90Var.e;
                v22Var2.I2 = z;
                if (!z) {
                    v22Var2.J2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                v22 v22Var = (v22) this.c.e;
                if (this.b) {
                    v22Var.L2.setAlpha(0.0f);
                    v22Var.L2.setVisibility(0);
                    int M = nm.M(36.0f);
                    for (int i = 0; i < v22Var.J1.size(); i++) {
                        ((p32) v22Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                v22Var.E2.setAlpha(0.0f);
                v22Var.E2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
