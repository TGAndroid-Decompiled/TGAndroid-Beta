package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final v12 c;

    public l12(v12 v12Var, boolean z, byte b) {
        this.a = b;
        this.c = v12Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        v12 v12Var = this.c;
        switch (b) {
            case 0:
                w22 w22Var = v12Var.e;
                if (!z) {
                    w22Var.I2.setVisibility(8);
                    M = 0;
                } else {
                    w22Var.B2.setVisibility(8);
                    M = pl.M(36.0f);
                }
                for (int i = 0; i < w22Var.G1.size(); i++) {
                    ((r32) w22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (v12Var.a == animator) {
                    v12Var.a = null;
                    return;
                }
                return;
            default:
                w22 w22Var2 = v12Var.e;
                w22Var2.F2 = z;
                if (!z) {
                    w22Var2.G2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                w22 w22Var = this.c.e;
                if (this.b) {
                    w22Var.I2.setAlpha(0.0f);
                    w22Var.I2.setVisibility(0);
                    int M = pl.M(36.0f);
                    for (int i = 0; i < w22Var.G1.size(); i++) {
                        ((r32) w22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                w22Var.B2.setAlpha(0.0f);
                w22Var.B2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
