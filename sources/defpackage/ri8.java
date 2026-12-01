package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ri8 extends AnimatorListenerAdapter {
    public final byte a;
    public final si8 b;

    public ri8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.h = false;
                si8Var.a = si8Var.c;
                si8Var.invalidate();
                int i = si8Var.K;
                if (i >= 0) {
                    si8Var.b(i);
                    si8Var.K = -1;
                    return;
                }
                return;
            default:
                si8Var.n = false;
                si8Var.h = false;
                si8Var.invalidate();
                int i2 = si8Var.K;
                if (i2 >= 0) {
                    si8Var.b(i2);
                    si8Var.K = -1;
                }
                si8Var.a();
                return;
        }
    }
}
