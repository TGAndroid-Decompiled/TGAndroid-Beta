package defpackage;

import android.animation.ValueAnimator;
public final class s45 implements Runnable {
    public final byte a;
    public final c55 b;

    public s45(c55 c55Var, byte b) {
        this.a = b;
        this.b = c55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c55 c55Var = this.b;
        switch (b) {
            case 0:
                c55Var.p1 = false;
                return;
            default:
                Object obj = c55.Q1;
                if (!c55Var.L && c55Var.L1 > 0) {
                    ValueAnimator valueAnimator = c55Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    c55Var.P1 = ofFloat;
                    ofFloat.addUpdateListener(new y84(c55Var, c55Var.L1, new int[1], (byte) 1));
                    c55Var.P1.setDuration(250L);
                    c55Var.P1.setInterpolator(kb.w);
                    c55Var.P1.start();
                    return;
                }
                return;
        }
    }
}
