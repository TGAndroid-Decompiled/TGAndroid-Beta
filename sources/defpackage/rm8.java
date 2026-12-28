package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sm8 b;

    public rm8(sm8 sm8Var, byte b) {
        this.a = b;
        this.b = sm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sm8 sm8Var = this.b;
        switch (b) {
            case 0:
                sm8Var.h = false;
                sm8Var.a = sm8Var.c;
                sm8Var.invalidate();
                int i = sm8Var.N;
                if (i >= 0) {
                    sm8Var.b(i);
                    sm8Var.N = -1;
                    return;
                }
                return;
            default:
                sm8Var.n = false;
                sm8Var.h = false;
                sm8Var.invalidate();
                int i2 = sm8Var.N;
                if (i2 >= 0) {
                    sm8Var.b(i2);
                    sm8Var.N = -1;
                }
                sm8Var.a();
                return;
        }
    }
}
