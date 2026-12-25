package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final am3 b;

    public tl3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.Y3 = 1.0f;
                am3Var.b4 = null;
                am3Var.c4 = null;
                am3Var.d4 = null;
                am3Var.invalidate();
                return;
            case 1:
                am3Var.Z3 = 1.0f;
                am3Var.invalidate();
                return;
            default:
                boolean z = am3Var.V2;
                if (am3Var.T2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (am3Var.U2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = am3Var.y4;
                if (i5 != i4) {
                    am3Var.D(i5, i4);
                } else {
                    am3Var.C4 = false;
                    am3Var.A4 = i5;
                }
                am3Var.invalidate();
                return;
        }
    }
}
