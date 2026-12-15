package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class an8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bn8 b;

    public an8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.h = false;
                bn8Var.a = bn8Var.c;
                bn8Var.invalidate();
                int i = bn8Var.K;
                if (i >= 0) {
                    bn8Var.b(i);
                    bn8Var.K = -1;
                    return;
                }
                return;
            default:
                bn8Var.n = false;
                bn8Var.h = false;
                bn8Var.invalidate();
                int i2 = bn8Var.K;
                if (i2 >= 0) {
                    bn8Var.b(i2);
                    bn8Var.K = -1;
                }
                bn8Var.a();
                return;
        }
    }
}
