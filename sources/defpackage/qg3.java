package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qg3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xg3 b;

    public qg3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                xg3Var.W3 = 1.0f;
                xg3Var.Z3 = null;
                xg3Var.a4 = null;
                xg3Var.b4 = null;
                xg3Var.invalidate();
                return;
            case 1:
                xg3Var.X3 = 1.0f;
                xg3Var.invalidate();
                return;
            default:
                boolean z = xg3Var.T2;
                if (xg3Var.R2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (xg3Var.S2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = xg3Var.w4;
                if (i5 != i4) {
                    xg3Var.I(i5, i4);
                } else {
                    xg3Var.A4 = false;
                    xg3Var.y4 = i5;
                }
                xg3Var.invalidate();
                return;
        }
    }
}
