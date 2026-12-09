package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final im8 b;

    public hm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                im8Var.h = false;
                im8Var.a = im8Var.c;
                im8Var.invalidate();
                int i = im8Var.K;
                if (i >= 0) {
                    im8Var.b(i);
                    im8Var.K = -1;
                    return;
                }
                return;
            default:
                im8Var.n = false;
                im8Var.h = false;
                im8Var.invalidate();
                int i2 = im8Var.K;
                if (i2 >= 0) {
                    im8Var.b(i2);
                    im8Var.K = -1;
                }
                im8Var.a();
                return;
        }
    }
}
