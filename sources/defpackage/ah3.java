package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ah3 extends AnimatorListenerAdapter {
    public final byte a;
    public final hh3 b;

    public ah3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        hh3 hh3Var = this.b;
        switch (b) {
            case 0:
                hh3Var.Z3 = 1.0f;
                hh3Var.c4 = null;
                hh3Var.d4 = null;
                hh3Var.e4 = null;
                hh3Var.invalidate();
                return;
            case 1:
                hh3Var.a4 = 1.0f;
                hh3Var.invalidate();
                return;
            default:
                boolean z = hh3Var.W2;
                if (hh3Var.U2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (hh3Var.V2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = hh3Var.z4;
                if (i5 != i4) {
                    hh3Var.B(i5, i4);
                } else {
                    hh3Var.D4 = false;
                    hh3Var.B4 = i5;
                }
                hh3Var.invalidate();
                return;
        }
    }
}
