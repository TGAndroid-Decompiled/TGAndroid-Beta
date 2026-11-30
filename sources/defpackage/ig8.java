package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ig8 extends AnimatorListenerAdapter {
    public final byte a;
    public final jg8 b;

    public ig8(jg8 jg8Var, byte b) {
        this.a = b;
        this.b = jg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 0:
                jg8Var.h = false;
                jg8Var.a = jg8Var.c;
                jg8Var.invalidate();
                int i = jg8Var.K;
                if (i >= 0) {
                    jg8Var.b(i);
                    jg8Var.K = -1;
                    return;
                }
                return;
            default:
                jg8Var.n = false;
                jg8Var.h = false;
                jg8Var.invalidate();
                int i2 = jg8Var.K;
                if (i2 >= 0) {
                    jg8Var.b(i2);
                    jg8Var.K = -1;
                }
                jg8Var.a();
                return;
        }
    }
}
