package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final yh3 b;

    public rh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 0:
                yh3Var.V3 = 1.0f;
                yh3Var.Y3 = null;
                yh3Var.Z3 = null;
                yh3Var.a4 = null;
                yh3Var.invalidate();
                return;
            case 1:
                yh3Var.W3 = 1.0f;
                yh3Var.invalidate();
                return;
            default:
                boolean z = yh3Var.S2;
                if (yh3Var.Q2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (yh3Var.R2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = yh3Var.v4;
                if (i5 != i4) {
                    yh3Var.F(i5, i4);
                } else {
                    yh3Var.z4 = false;
                    yh3Var.x4 = i5;
                }
                yh3Var.invalidate();
                return;
        }
    }
}
