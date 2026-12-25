package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n32 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final x32 c;

    public n32(x32 x32Var, boolean z, byte b) {
        this.a = b;
        this.c = x32Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        x32 x32Var = this.c;
        switch (b) {
            case 0:
                y42 y42Var = x32Var.e;
                if (!z) {
                    y42Var.L2.setVisibility(8);
                    M = 0;
                } else {
                    y42Var.E2.setVisibility(8);
                    M = cn.M(36.0f);
                }
                for (int i = 0; i < y42Var.J1.size(); i++) {
                    ((s52) y42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (x32Var.a == animator) {
                    x32Var.a = null;
                    return;
                }
                return;
            default:
                y42 y42Var2 = x32Var.e;
                y42Var2.I2 = z;
                if (!z) {
                    y42Var2.J2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                y42 y42Var = this.c.e;
                if (this.b) {
                    y42Var.L2.setAlpha(0.0f);
                    y42Var.L2.setVisibility(0);
                    int M = cn.M(36.0f);
                    for (int i = 0; i < y42Var.J1.size(); i++) {
                        ((s52) y42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                y42Var.E2.setAlpha(0.0f);
                y42Var.E2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
