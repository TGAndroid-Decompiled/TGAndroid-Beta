package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qf3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xf3 b;

    public qf3(xf3 xf3Var, byte b) {
        this.a = b;
        this.b = xf3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        xf3 xf3Var = this.b;
        switch (b) {
            case 0:
                xf3Var.W3 = 1.0f;
                xf3Var.Z3 = null;
                xf3Var.a4 = null;
                xf3Var.b4 = null;
                xf3Var.invalidate();
                return;
            case 1:
                xf3Var.X3 = 1.0f;
                xf3Var.invalidate();
                return;
            default:
                boolean z = xf3Var.T2;
                if (xf3Var.R2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (xf3Var.S2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = xf3Var.w4;
                if (i5 != i4) {
                    xf3Var.I(i5, i4);
                } else {
                    xf3Var.A4 = false;
                    xf3Var.y4 = i5;
                }
                xf3Var.invalidate();
                return;
        }
    }
}
