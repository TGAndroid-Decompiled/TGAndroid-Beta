package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fv8 extends AnimatorListenerAdapter {
    public final byte a;
    public final gv8 b;

    public fv8(gv8 gv8Var, byte b) {
        this.a = b;
        this.b = gv8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gv8 gv8Var = this.b;
        switch (b) {
            case 0:
                gv8Var.h = false;
                gv8Var.a = gv8Var.c;
                gv8Var.invalidate();
                int i = gv8Var.N;
                if (i >= 0) {
                    gv8Var.b(i);
                    gv8Var.N = -1;
                    return;
                }
                return;
            default:
                gv8Var.n = false;
                gv8Var.h = false;
                gv8Var.invalidate();
                int i2 = gv8Var.N;
                if (i2 >= 0) {
                    gv8Var.b(i2);
                    gv8Var.N = -1;
                }
                gv8Var.a();
                return;
        }
    }
}
