package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xh3 b;

    public qh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 0:
                xh3Var.V3 = 1.0f;
                xh3Var.Y3 = null;
                xh3Var.Z3 = null;
                xh3Var.a4 = null;
                xh3Var.invalidate();
                return;
            case 1:
                xh3Var.W3 = 1.0f;
                xh3Var.invalidate();
                return;
            default:
                boolean z = xh3Var.S2;
                if (xh3Var.Q2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (xh3Var.R2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = xh3Var.v4;
                if (i5 != i4) {
                    xh3Var.E(i5, i4);
                } else {
                    xh3Var.z4 = false;
                    xh3Var.x4 = i5;
                }
                xh3Var.invalidate();
                return;
        }
    }
}
