package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mg3 extends AnimatorListenerAdapter {
    public final byte a;
    public final tg3 b;

    public mg3(tg3 tg3Var, byte b) {
        this.a = b;
        this.b = tg3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        byte b = this.a;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                tg3Var.W3 = 1.0f;
                tg3Var.Z3 = null;
                tg3Var.a4 = null;
                tg3Var.b4 = null;
                tg3Var.invalidate();
                return;
            case 1:
                tg3Var.X3 = 1.0f;
                tg3Var.invalidate();
                return;
            default:
                boolean z = tg3Var.T2;
                if (tg3Var.R2) {
                    i = 2;
                } else {
                    i = 0;
                }
                int i3 = (z ? 1 : 0) + i;
                if (tg3Var.S2) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                int i4 = i3 + i2;
                int i5 = tg3Var.w4;
                if (i5 != i4) {
                    tg3Var.G(i5, i4);
                } else {
                    tg3Var.A4 = false;
                    tg3Var.y4 = i5;
                }
                tg3Var.invalidate();
                return;
        }
    }
}
