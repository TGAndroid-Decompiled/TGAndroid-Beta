package defpackage;

import android.animation.ValueAnimator;
public final class vm3 implements Runnable {
    public final byte a;
    public final wm3 b;

    public vm3(wm3 wm3Var, byte b) {
        this.a = b;
        this.b = wm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wm3 wm3Var = this.b;
        switch (b) {
            case 0:
                oo3 oo3Var = wm3Var.f0;
                ValueAnimator valueAnimator = oo3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                oo3Var.o0 = null;
                return;
            default:
                wm3Var.x = false;
                wm3Var.invalidate();
                return;
        }
    }
}
