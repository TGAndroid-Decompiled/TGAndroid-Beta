package defpackage;

import android.animation.ValueAnimator;
public final class m05 implements Runnable {
    public final byte a;
    public final w05 b;

    public m05(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.m1 = false;
                return;
            default:
                Object obj = w05.N1;
                if (!w05Var.I && w05Var.I1 > 0) {
                    ValueAnimator valueAnimator = w05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    w05Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new c64(w05Var, w05Var.I1, new int[1], (byte) 1));
                    w05Var.M1.setDuration(250L);
                    w05Var.M1.setInterpolator(kb.w);
                    w05Var.M1.start();
                    return;
                }
                return;
        }
    }
}
