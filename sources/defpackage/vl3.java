package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final cm3 b;

    public vl3(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                cm3Var.Y3 = 1.0f;
                cm3Var.b4 = null;
                cm3Var.c4 = null;
                cm3Var.d4 = null;
                cm3Var.invalidate();
                return;
            case 1:
                cm3Var.Z3 = 1.0f;
                cm3Var.invalidate();
                return;
            default:
                boolean z = cm3Var.V2;
                if (cm3Var.T2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (cm3Var.U2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = cm3Var.y4;
                if (i5 != i4) {
                    cm3Var.D(i5, i4);
                } else {
                    cm3Var.C4 = false;
                    cm3Var.A4 = i5;
                }
                cm3Var.invalidate();
                return;
        }
    }
}
