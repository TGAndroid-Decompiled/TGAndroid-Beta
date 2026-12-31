package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final qj8 b;

    public pj8(qj8 qj8Var, byte b) {
        this.a = b;
        this.b = qj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qj8 qj8Var = this.b;
        switch (b) {
            case 0:
                qj8Var.h = false;
                qj8Var.a = qj8Var.c;
                qj8Var.invalidate();
                int i = qj8Var.N;
                if (i >= 0) {
                    qj8Var.b(i);
                    qj8Var.N = -1;
                    return;
                }
                return;
            default:
                qj8Var.n = false;
                qj8Var.h = false;
                qj8Var.invalidate();
                int i2 = qj8Var.N;
                if (i2 >= 0) {
                    qj8Var.b(i2);
                    qj8Var.N = -1;
                }
                qj8Var.a();
                return;
        }
    }
}
