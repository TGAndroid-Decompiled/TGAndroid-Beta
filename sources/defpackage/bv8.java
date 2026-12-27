package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bv8 extends AnimatorListenerAdapter {
    public final byte a;
    public final cv8 b;

    public bv8(cv8 cv8Var, byte b) {
        this.a = b;
        this.b = cv8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cv8 cv8Var = this.b;
        switch (b) {
            case 0:
                cv8Var.h = false;
                cv8Var.a = cv8Var.c;
                cv8Var.invalidate();
                int i = cv8Var.N;
                if (i >= 0) {
                    cv8Var.b(i);
                    cv8Var.N = -1;
                    return;
                }
                return;
            default:
                cv8Var.n = false;
                cv8Var.h = false;
                cv8Var.invalidate();
                int i2 = cv8Var.N;
                if (i2 >= 0) {
                    cv8Var.b(i2);
                    cv8Var.N = -1;
                }
                cv8Var.a();
                return;
        }
    }
}
