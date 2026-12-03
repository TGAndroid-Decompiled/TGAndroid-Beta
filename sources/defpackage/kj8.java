package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final lj8 b;

    public kj8(lj8 lj8Var, byte b) {
        this.a = b;
        this.b = lj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lj8 lj8Var = this.b;
        switch (b) {
            case 0:
                lj8Var.h = false;
                lj8Var.a = lj8Var.c;
                lj8Var.invalidate();
                int i = lj8Var.K;
                if (i >= 0) {
                    lj8Var.b(i);
                    lj8Var.K = -1;
                    return;
                }
                return;
            default:
                lj8Var.n = false;
                lj8Var.h = false;
                lj8Var.invalidate();
                int i2 = lj8Var.K;
                if (i2 >= 0) {
                    lj8Var.b(i2);
                    lj8Var.K = -1;
                }
                lj8Var.a();
                return;
        }
    }
}
