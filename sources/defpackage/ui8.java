package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ui8 extends AnimatorListenerAdapter {
    public final byte a;
    public final vi8 b;

    public ui8(vi8 vi8Var, byte b) {
        this.a = b;
        this.b = vi8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vi8 vi8Var = this.b;
        switch (b) {
            case 0:
                vi8Var.h = false;
                vi8Var.a = vi8Var.c;
                vi8Var.invalidate();
                int i = vi8Var.K;
                if (i >= 0) {
                    vi8Var.b(i);
                    vi8Var.K = -1;
                    return;
                }
                return;
            default:
                vi8Var.n = false;
                vi8Var.h = false;
                vi8Var.invalidate();
                int i2 = vi8Var.K;
                if (i2 >= 0) {
                    vi8Var.b(i2);
                    vi8Var.K = -1;
                }
                vi8Var.a();
                return;
        }
    }
}
