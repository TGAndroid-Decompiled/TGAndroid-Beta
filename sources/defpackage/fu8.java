package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fu8 extends AnimatorListenerAdapter {
    public final byte a;
    public final gu8 b;

    public fu8(gu8 gu8Var, byte b) {
        this.a = b;
        this.b = gu8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gu8 gu8Var = this.b;
        switch (b) {
            case 0:
                gu8Var.h = false;
                gu8Var.a = gu8Var.c;
                gu8Var.invalidate();
                int i = gu8Var.N;
                if (i >= 0) {
                    gu8Var.b(i);
                    gu8Var.N = -1;
                    return;
                }
                return;
            default:
                gu8Var.n = false;
                gu8Var.h = false;
                gu8Var.invalidate();
                int i2 = gu8Var.N;
                if (i2 >= 0) {
                    gu8Var.b(i2);
                    gu8Var.N = -1;
                }
                gu8Var.a();
                return;
        }
    }
}
