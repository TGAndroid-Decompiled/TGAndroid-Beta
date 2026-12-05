package defpackage;

import android.animation.ValueAnimator;
public final class li3 implements Runnable {
    public final byte a;
    public final mi3 b;

    public li3(mi3 mi3Var, byte b) {
        this.a = b;
        this.b = mi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi3 mi3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = mi3Var.c0;
                ValueAnimator valueAnimator = gk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                gk3Var.l0 = null;
                return;
            default:
                mi3Var.x = false;
                mi3Var.invalidate();
                return;
        }
    }
}
