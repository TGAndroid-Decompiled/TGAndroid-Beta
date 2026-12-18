package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final yk3 b;

    public rk3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.Y3 = 1.0f;
                yk3Var.b4 = null;
                yk3Var.c4 = null;
                yk3Var.d4 = null;
                yk3Var.invalidate();
                return;
            case 1:
                yk3Var.Z3 = 1.0f;
                yk3Var.invalidate();
                return;
            default:
                boolean z = yk3Var.V2;
                if (yk3Var.T2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (yk3Var.U2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = yk3Var.y4;
                if (i5 != i4) {
                    yk3Var.D(i5, i4);
                } else {
                    yk3Var.C4 = false;
                    yk3Var.A4 = i5;
                }
                yk3Var.invalidate();
                return;
        }
    }
}
