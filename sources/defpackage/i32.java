package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i32 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final s32 c;

    public i32(s32 s32Var, boolean z, byte b) {
        this.a = b;
        this.c = s32Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int M;
        byte b = this.a;
        boolean z = this.b;
        s32 s32Var = this.c;
        switch (b) {
            case 0:
                t42 t42Var = s32Var.e;
                if (!z) {
                    t42Var.L2.setVisibility(8);
                    M = 0;
                } else {
                    t42Var.E2.setVisibility(8);
                    M = an.M(36.0f);
                }
                for (int i = 0; i < t42Var.J1.size(); i++) {
                    ((n52) t42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                }
                if (s32Var.a == animator) {
                    s32Var.a = null;
                    return;
                }
                return;
            default:
                t42 t42Var2 = s32Var.e;
                t42Var2.I2 = z;
                if (!z) {
                    t42Var2.J2.setVisibility(8);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                t42 t42Var = this.c.e;
                if (this.b) {
                    t42Var.L2.setAlpha(0.0f);
                    t42Var.L2.setVisibility(0);
                    int M = an.M(36.0f);
                    for (int i = 0; i < t42Var.J1.size(); i++) {
                        ((n52) t42Var.J1.valueAt(i)).setMeasureOffsetY(M);
                    }
                    return;
                }
                t42Var.E2.setAlpha(0.0f);
                t42Var.E2.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
