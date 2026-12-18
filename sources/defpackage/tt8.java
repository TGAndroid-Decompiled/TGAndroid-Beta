package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tt8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ut8 b;

    public tt8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.h = false;
                ut8Var.a = ut8Var.c;
                ut8Var.invalidate();
                int i = ut8Var.N;
                if (i >= 0) {
                    ut8Var.b(i);
                    ut8Var.N = -1;
                    return;
                }
                return;
            default:
                ut8Var.n = false;
                ut8Var.h = false;
                ut8Var.invalidate();
                int i2 = ut8Var.N;
                if (i2 >= 0) {
                    ut8Var.b(i2);
                    ut8Var.N = -1;
                }
                ut8Var.a();
                return;
        }
    }
}
