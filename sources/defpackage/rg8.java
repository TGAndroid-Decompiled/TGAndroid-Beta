package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sg8 b;

    public rg8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.h = false;
                sg8Var.a = sg8Var.c;
                sg8Var.invalidate();
                int i = sg8Var.K;
                if (i >= 0) {
                    sg8Var.b(i);
                    sg8Var.K = -1;
                    return;
                }
                return;
            default:
                sg8Var.n = false;
                sg8Var.h = false;
                sg8Var.invalidate();
                int i2 = sg8Var.K;
                if (i2 >= 0) {
                    sg8Var.b(i2);
                    sg8Var.K = -1;
                }
                sg8Var.a();
                return;
        }
    }
}
