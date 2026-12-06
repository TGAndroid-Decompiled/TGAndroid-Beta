package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class al8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bl8 b;

    public al8(bl8 bl8Var, byte b) {
        this.a = b;
        this.b = bl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bl8 bl8Var = this.b;
        switch (b) {
            case 0:
                bl8Var.h = false;
                bl8Var.a = bl8Var.c;
                bl8Var.invalidate();
                int i = bl8Var.K;
                if (i >= 0) {
                    bl8Var.b(i);
                    bl8Var.K = -1;
                    return;
                }
                return;
            default:
                bl8Var.n = false;
                bl8Var.h = false;
                bl8Var.invalidate();
                int i2 = bl8Var.K;
                if (i2 >= 0) {
                    bl8Var.b(i2);
                    bl8Var.K = -1;
                }
                bl8Var.a();
                return;
        }
    }
}
