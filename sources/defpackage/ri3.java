package defpackage;

import android.animation.ValueAnimator;
public final class ri3 implements Runnable {
    public final byte a;
    public final si3 b;

    public ri3(si3 si3Var, byte b) {
        this.a = b;
        this.b = si3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si3 si3Var = this.b;
        switch (b) {
            case 0:
                mk3 mk3Var = si3Var.c0;
                ValueAnimator valueAnimator = mk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                mk3Var.l0 = null;
                return;
            default:
                si3Var.x = false;
                si3Var.invalidate();
                return;
        }
    }
}
