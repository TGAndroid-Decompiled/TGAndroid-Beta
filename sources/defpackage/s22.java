package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s22 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final c32 c;

    public s22(c32 c32Var, boolean z, byte b) {
        this.a = b;
        this.c = c32Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        c32 c32Var = this.c;
        switch (b) {
            case 0:
                d42 d42Var = c32Var.e;
                if (!z) {
                    d42Var.L2.setVisibility(8);
                    M = 0;
                } else {
                    d42Var.E2.setVisibility(8);
                    M = cm.M(36.0f);
                }
                for (int i = 0; i < d42Var.J1.size(); i++) {
                    ((x42) d42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (c32Var.a == animator) {
                    c32Var.a = null;
                    return;
                }
                return;
            default:
                d42 d42Var2 = c32Var.e;
                d42Var2.I2 = z;
                if (!z) {
                    d42Var2.J2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                d42 d42Var = this.c.e;
                if (this.b) {
                    d42Var.L2.setAlpha(0.0f);
                    d42Var.L2.setVisibility(0);
                    int M = cm.M(36.0f);
                    for (int i = 0; i < d42Var.J1.size(); i++) {
                        ((x42) d42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                d42Var.E2.setAlpha(0.0f);
                d42Var.E2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
