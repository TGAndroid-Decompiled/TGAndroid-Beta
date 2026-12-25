package defpackage;

import android.animation.ValueAnimator;
public final class an3 implements Runnable {
    public final byte a;
    public final bn3 b;

    public an3(bn3 bn3Var, byte b) {
        this.a = b;
        this.b = bn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn3 bn3Var = this.b;
        switch (b) {
            case 0:
                to3 to3Var = bn3Var.f0;
                ValueAnimator valueAnimator = to3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                to3Var.o0 = null;
                return;
            default:
                bn3Var.x = false;
                bn3Var.invalidate();
                return;
        }
    }
}
