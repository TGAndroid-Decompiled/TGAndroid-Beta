package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ol3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vl3 b;

    public ol3(vl3 vl3Var, byte b) {
        this.a = b;
        this.b = vl3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        vl3 vl3Var = this.b;
        switch (b) {
            case 0:
                vl3Var.Z3 = 1.0f;
                vl3Var.c4 = null;
                vl3Var.d4 = null;
                vl3Var.e4 = null;
                vl3Var.invalidate();
                return;
            case 1:
                vl3Var.a4 = 1.0f;
                vl3Var.invalidate();
                return;
            default:
                boolean z = vl3Var.W2;
                if (vl3Var.U2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (vl3Var.V2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = vl3Var.z4;
                if (i5 != i4) {
                    vl3Var.B(i5, i4);
                } else {
                    vl3Var.D4 = false;
                    vl3Var.B4 = i5;
                }
                vl3Var.invalidate();
                return;
        }
    }
}
