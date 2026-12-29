package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jo8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ko8 b;

    public jo8(ko8 ko8Var, byte b) {
        this.a = b;
        this.b = ko8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ko8 ko8Var = this.b;
        switch (b) {
            case 0:
                ko8Var.h = false;
                ko8Var.a = ko8Var.c;
                ko8Var.invalidate();
                int i = ko8Var.N;
                if (i >= 0) {
                    ko8Var.b(i);
                    ko8Var.N = -1;
                    return;
                }
                return;
            default:
                ko8Var.n = false;
                ko8Var.h = false;
                ko8Var.invalidate();
                int i2 = ko8Var.N;
                if (i2 >= 0) {
                    ko8Var.b(i2);
                    ko8Var.N = -1;
                }
                ko8Var.a();
                return;
        }
    }
}
