package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bn8 extends AnimatorListenerAdapter {
    public final byte a;
    public final cn8 b;

    public bn8(cn8 cn8Var, byte b) {
        this.a = b;
        this.b = cn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cn8 cn8Var = this.b;
        switch (b) {
            case 0:
                cn8Var.h = false;
                cn8Var.a = cn8Var.c;
                cn8Var.invalidate();
                int i = cn8Var.K;
                if (i >= 0) {
                    cn8Var.b(i);
                    cn8Var.K = -1;
                    return;
                }
                return;
            default:
                cn8Var.n = false;
                cn8Var.h = false;
                cn8Var.invalidate();
                int i2 = cn8Var.K;
                if (i2 >= 0) {
                    cn8Var.b(i2);
                    cn8Var.K = -1;
                }
                cn8Var.a();
                return;
        }
    }
}
