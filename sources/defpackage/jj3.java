package defpackage;

import android.animation.ValueAnimator;
public final class jj3 implements Runnable {
    public final byte a;
    public final kj3 b;

    public jj3(kj3 kj3Var, byte b) {
        this.a = b;
        this.b = kj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj3 kj3Var = this.b;
        switch (b) {
            case 0:
                dl3 dl3Var = kj3Var.c0;
                ValueAnimator valueAnimator = dl3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                dl3Var.l0 = null;
                return;
            default:
                kj3Var.x = false;
                kj3Var.invalidate();
                return;
        }
    }
}
