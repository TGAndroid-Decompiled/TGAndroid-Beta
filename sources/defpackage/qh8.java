package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final rh8 b;

    public qh8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.h = false;
                rh8Var.a = rh8Var.c;
                rh8Var.invalidate();
                int i = rh8Var.K;
                if (i >= 0) {
                    rh8Var.b(i);
                    rh8Var.K = -1;
                    return;
                }
                return;
            default:
                rh8Var.n = false;
                rh8Var.h = false;
                rh8Var.invalidate();
                int i2 = rh8Var.K;
                if (i2 >= 0) {
                    rh8Var.b(i2);
                    rh8Var.K = -1;
                }
                rh8Var.a();
                return;
        }
    }
}
