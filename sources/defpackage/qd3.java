package defpackage;

import android.animation.ValueAnimator;
public final class qd3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yd3 b;

    public qd3(yd3 yd3Var, od9 od9Var, byte b) {
        this.a = b;
        this.b = yd3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                yd3Var.Q();
                return;
            default:
                yd3Var.M();
                return;
        }
    }
}
