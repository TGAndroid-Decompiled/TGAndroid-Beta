package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u12 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final e22 c;

    public u12(e22 e22Var, boolean z, byte b) {
        this.a = b;
        this.c = e22Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        e22 e22Var = this.c;
        switch (b) {
            case 0:
                f32 f32Var = e22Var.e;
                if (!z) {
                    f32Var.I2.setVisibility(8);
                    M = 0;
                } else {
                    f32Var.B2.setVisibility(8);
                    M = bm.M(36.0f);
                }
                for (int i = 0; i < f32Var.G1.size(); i++) {
                    ((a42) f32Var.G1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (e22Var.a == animator) {
                    e22Var.a = null;
                    return;
                }
                return;
            default:
                f32 f32Var2 = e22Var.e;
                f32Var2.F2 = z;
                if (!z) {
                    f32Var2.G2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                f32 f32Var = this.c.e;
                if (this.b) {
                    f32Var.I2.setAlpha(0.0f);
                    f32Var.I2.setVisibility(0);
                    int M = bm.M(36.0f);
                    for (int i = 0; i < f32Var.G1.size(); i++) {
                        ((a42) f32Var.G1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                f32Var.B2.setAlpha(0.0f);
                f32Var.B2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
