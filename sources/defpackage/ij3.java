package defpackage;

import android.animation.ValueAnimator;
public final class ij3 implements Runnable {
    public final byte a;
    public final jj3 b;

    public ij3(jj3 jj3Var, byte b) {
        this.a = b;
        this.b = jj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj3 jj3Var = this.b;
        switch (b) {
            case 0:
                cl3 cl3Var = jj3Var.c0;
                ValueAnimator valueAnimator = cl3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                cl3Var.l0 = null;
                return;
            default:
                jj3Var.x = false;
                jj3Var.invalidate();
                return;
        }
    }
}
