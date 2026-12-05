package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tk8 extends AnimatorListenerAdapter {
    public final byte a;
    public final uk8 b;

    public tk8(uk8 uk8Var, byte b) {
        this.a = b;
        this.b = uk8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uk8 uk8Var = this.b;
        switch (b) {
            case 0:
                uk8Var.h = false;
                uk8Var.a = uk8Var.c;
                uk8Var.invalidate();
                int i = uk8Var.K;
                if (i >= 0) {
                    uk8Var.b(i);
                    uk8Var.K = -1;
                    return;
                }
                return;
            default:
                uk8Var.n = false;
                uk8Var.h = false;
                uk8Var.invalidate();
                int i2 = uk8Var.K;
                if (i2 >= 0) {
                    uk8Var.b(i2);
                    uk8Var.K = -1;
                }
                uk8Var.a();
                return;
        }
    }
}
