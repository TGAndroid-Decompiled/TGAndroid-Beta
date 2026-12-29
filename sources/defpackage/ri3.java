package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ri3 extends AnimatorListenerAdapter {
    public final byte a;
    public final yi3 b;

    public ri3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                yi3Var.Z3 = 1.0f;
                yi3Var.c4 = null;
                yi3Var.d4 = null;
                yi3Var.e4 = null;
                yi3Var.invalidate();
                return;
            case 1:
                yi3Var.a4 = 1.0f;
                yi3Var.invalidate();
                return;
            default:
                boolean z = yi3Var.W2;
                if (yi3Var.U2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (yi3Var.V2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = yi3Var.z4;
                if (i5 != i4) {
                    yi3Var.D(i5, i4);
                } else {
                    yi3Var.D4 = false;
                    yi3Var.B4 = i5;
                }
                yi3Var.invalidate();
                return;
        }
    }
}
