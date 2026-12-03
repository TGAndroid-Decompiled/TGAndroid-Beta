package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gh3 extends AnimatorListenerAdapter {
    public final byte a;
    public final nh3 b;

    public gh3(nh3 nh3Var, byte b) {
        this.a = b;
        this.b = nh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        nh3 nh3Var = this.b;
        switch (b) {
            case 0:
                nh3Var.W3 = 1.0f;
                nh3Var.Z3 = null;
                nh3Var.a4 = null;
                nh3Var.b4 = null;
                nh3Var.invalidate();
                return;
            case 1:
                nh3Var.X3 = 1.0f;
                nh3Var.invalidate();
                return;
            default:
                boolean z = nh3Var.T2;
                if (nh3Var.R2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (nh3Var.S2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = nh3Var.w4;
                if (i5 != i4) {
                    nh3Var.J(i5, i4);
                } else {
                    nh3Var.A4 = false;
                    nh3Var.y4 = i5;
                }
                nh3Var.invalidate();
                return;
        }
    }
}
