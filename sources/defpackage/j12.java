package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final t12 c;

    public j12(t12 t12Var, boolean z, byte b) {
        this.a = b;
        this.c = t12Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        t12 t12Var = this.c;
        switch (b) {
            case 0:
                u22 u22Var = t12Var.e;
                if (!z) {
                    u22Var.I2.setVisibility(8);
                    M = 0;
                } else {
                    u22Var.B2.setVisibility(8);
                    M = bm.M(36.0f);
                }
                for (int i = 0; i < u22Var.G1.size(); i++) {
                    ((p32) u22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (t12Var.a == animator) {
                    t12Var.a = null;
                    return;
                }
                return;
            default:
                u22 u22Var2 = t12Var.e;
                u22Var2.F2 = z;
                if (!z) {
                    u22Var2.G2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                u22 u22Var = this.c.e;
                if (this.b) {
                    u22Var.I2.setAlpha(0.0f);
                    u22Var.I2.setVisibility(0);
                    int M = bm.M(36.0f);
                    for (int i = 0; i < u22Var.G1.size(); i++) {
                        ((p32) u22Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                u22Var.B2.setAlpha(0.0f);
                u22Var.B2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
