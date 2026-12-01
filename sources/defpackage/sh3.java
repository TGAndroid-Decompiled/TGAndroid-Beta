package defpackage;

import android.animation.ValueAnimator;
public final class sh3 implements Runnable {
    public final byte a;
    public final th3 b;

    public sh3(th3 th3Var, byte b) {
        this.a = b;
        this.b = th3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        th3 th3Var = this.b;
        switch (b) {
            case 0:
                nj3 nj3Var = th3Var.c0;
                ValueAnimator valueAnimator = nj3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                nj3Var.l0 = null;
                return;
            default:
                th3Var.x = false;
                th3Var.invalidate();
                return;
        }
    }
}
