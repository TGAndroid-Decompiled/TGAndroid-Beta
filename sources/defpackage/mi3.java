package defpackage;

import android.animation.ValueAnimator;
public final class mi3 implements Runnable {
    public final byte a;
    public final ni3 b;

    public mi3(ni3 ni3Var, byte b) {
        this.a = b;
        this.b = ni3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni3 ni3Var = this.b;
        switch (b) {
            case 0:
                hk3 hk3Var = ni3Var.c0;
                ValueAnimator valueAnimator = hk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                hk3Var.l0 = null;
                return;
            default:
                ni3Var.x = false;
                ni3Var.invalidate();
                return;
        }
    }
}
