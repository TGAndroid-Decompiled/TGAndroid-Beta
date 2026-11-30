package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tf3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ag3 b;

    public tf3(ag3 ag3Var, byte b) {
        this.a = b;
        this.b = ag3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                ag3Var.W3 = 1.0f;
                ag3Var.Z3 = null;
                ag3Var.a4 = null;
                ag3Var.b4 = null;
                ag3Var.invalidate();
                return;
            case 1:
                ag3Var.X3 = 1.0f;
                ag3Var.invalidate();
                return;
            default:
                boolean z = ag3Var.T2;
                if (ag3Var.R2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (ag3Var.S2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = ag3Var.w4;
                if (i5 != i4) {
                    ag3Var.I(i5, i4);
                } else {
                    ag3Var.A4 = false;
                    ag3Var.y4 = i5;
                }
                ag3Var.invalidate();
                return;
        }
    }
}
