package defpackage;

import android.animation.ValueAnimator;
public final class p05 implements Runnable {
    public final byte a;
    public final z05 b;

    public p05(z05 z05Var, byte b) {
        this.a = b;
        this.b = z05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z05 z05Var = this.b;
        switch (b) {
            case 0:
                z05Var.m1 = false;
                return;
            default:
                Object obj = z05.N1;
                if (!z05Var.I && z05Var.I1 > 0) {
                    ValueAnimator valueAnimator = z05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    z05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new f64(z05Var, z05Var.I1, new int[1], (byte) 1));
                    z05Var.M1.setDuration(250L);
                    z05Var.M1.setInterpolator(kb.w);
                    z05Var.M1.start();
                    return;
                }
                return;
        }
    }
}
