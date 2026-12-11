package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final a22 c;

    public q12(a22 a22Var, boolean z, byte b) {
        this.a = b;
        this.c = a22Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        a22 a22Var = this.c;
        switch (b) {
            case 0:
                b32 b32Var = a22Var.e;
                if (!z) {
                    b32Var.I2.setVisibility(8);
                    M = 0;
                } else {
                    b32Var.B2.setVisibility(8);
                    M = am.M(36.0f);
                }
                for (int i = 0; i < b32Var.G1.size(); i++) {
                    ((w32) b32Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (a22Var.a == animator) {
                    a22Var.a = null;
                    return;
                }
                return;
            default:
                b32 b32Var2 = a22Var.e;
                b32Var2.F2 = z;
                if (!z) {
                    b32Var2.G2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                b32 b32Var = this.c.e;
                if (this.b) {
                    b32Var.I2.setAlpha(0.0f);
                    b32Var.I2.setVisibility(0);
                    int M = am.M(36.0f);
                    for (int i = 0; i < b32Var.G1.size(); i++) {
                        ((w32) b32Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                b32Var.B2.setAlpha(0.0f);
                b32Var.B2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
