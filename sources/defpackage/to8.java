package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class to8 extends AnimatorListenerAdapter {
    public final byte a;
    public final uo8 b;

    public to8(uo8 uo8Var, byte b) {
        this.a = b;
        this.b = uo8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uo8 uo8Var = this.b;
        switch (b) {
            case 0:
                uo8Var.h = false;
                uo8Var.a = uo8Var.c;
                uo8Var.invalidate();
                int i = uo8Var.K;
                if (i >= 0) {
                    uo8Var.b(i);
                    uo8Var.K = -1;
                    return;
                }
                return;
            default:
                uo8Var.n = false;
                uo8Var.h = false;
                uo8Var.invalidate();
                int i2 = uo8Var.K;
                if (i2 >= 0) {
                    uo8Var.b(i2);
                    uo8Var.K = -1;
                }
                uo8Var.a();
                return;
        }
    }
}
