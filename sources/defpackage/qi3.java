package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qi3 extends AnimatorListenerAdapter {
    public final byte a;
    public final xi3 b;

    public qi3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                xi3Var.Z3 = 1.0f;
                xi3Var.c4 = null;
                xi3Var.d4 = null;
                xi3Var.e4 = null;
                xi3Var.invalidate();
                return;
            case 1:
                xi3Var.a4 = 1.0f;
                xi3Var.invalidate();
                return;
            default:
                boolean z = xi3Var.W2;
                if (xi3Var.U2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (xi3Var.V2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = xi3Var.z4;
                if (i5 != i4) {
                    xi3Var.D(i5, i4);
                } else {
                    xi3Var.D4 = false;
                    xi3Var.B4 = i5;
                }
                xi3Var.invalidate();
                return;
        }
    }
}
