package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p32 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final z32 c;

    public p32(z32 z32Var, boolean z, byte b) {
        this.a = b;
        this.c = z32Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        z32 z32Var = this.c;
        switch (b) {
            case 0:
                a52 a52Var = z32Var.e;
                if (!z) {
                    a52Var.L2.setVisibility(8);
                    M = 0;
                } else {
                    a52Var.E2.setVisibility(8);
                    M = cn.M(36.0f);
                }
                for (int i = 0; i < a52Var.J1.size(); i++) {
                    ((u52) a52Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (z32Var.a == animator) {
                    z32Var.a = null;
                    return;
                }
                return;
            default:
                a52 a52Var2 = z32Var.e;
                a52Var2.I2 = z;
                if (!z) {
                    a52Var2.J2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                a52 a52Var = this.c.e;
                if (this.b) {
                    a52Var.L2.setAlpha(0.0f);
                    a52Var.L2.setVisibility(0);
                    int M = cn.M(36.0f);
                    for (int i = 0; i < a52Var.J1.size(); i++) {
                        ((u52) a52Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                a52Var.E2.setAlpha(0.0f);
                a52Var.E2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
