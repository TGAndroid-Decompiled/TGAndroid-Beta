package defpackage;

import android.animation.ValueAnimator;
public final class cn3 implements Runnable {
    public final byte a;
    public final dn3 b;

    public cn3(dn3 dn3Var, byte b) {
        this.a = b;
        this.b = dn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dn3 dn3Var = this.b;
        switch (b) {
            case 0:
                vo3 vo3Var = dn3Var.f0;
                ValueAnimator valueAnimator = vo3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                vo3Var.o0 = null;
                return;
            default:
                dn3Var.x = false;
                dn3Var.invalidate();
                return;
        }
    }
}
