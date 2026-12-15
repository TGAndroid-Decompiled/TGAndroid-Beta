package defpackage;

import android.animation.ValueAnimator;
public final class o05 implements Runnable {
    public final byte a;
    public final y05 b;

    public o05(y05 y05Var, byte b) {
        this.a = b;
        this.b = y05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y05 y05Var = this.b;
        switch (b) {
            case 0:
                y05Var.m1 = false;
                return;
            default:
                Object obj = y05.N1;
                if (!y05Var.I && y05Var.I1 > 0) {
                    ValueAnimator valueAnimator = y05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    y05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new e64(y05Var, y05Var.I1, new int[1], (byte) 1));
                    y05Var.M1.setDuration(250L);
                    y05Var.M1.setInterpolator(kb.w);
                    y05Var.M1.start();
                    return;
                }
                return;
        }
    }
}
