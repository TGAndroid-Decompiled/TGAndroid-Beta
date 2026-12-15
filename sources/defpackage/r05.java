package defpackage;

import android.animation.ValueAnimator;
public final class r05 implements Runnable {
    public final byte a;
    public final b15 b;

    public r05(b15 b15Var, byte b) {
        this.a = b;
        this.b = b15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b15 b15Var = this.b;
        switch (b) {
            case 0:
                b15Var.m1 = false;
                return;
            default:
                Object obj = b15.N1;
                if (!b15Var.I && b15Var.I1 > 0) {
                    ValueAnimator valueAnimator = b15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    b15Var.M1 = ofFloat;
                    ofFloat.addUpdateListener(new f64(b15Var, b15Var.I1, new int[1], (byte) 1));
                    b15Var.M1.setDuration(250L);
                    b15Var.M1.setInterpolator(kb.w);
                    b15Var.M1.start();
                    return;
                }
                return;
        }
    }
}
