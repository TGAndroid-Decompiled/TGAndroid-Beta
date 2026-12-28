package defpackage;

import android.animation.ValueAnimator;
public final class ut8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xt8 b;

    public ut8(xt8 xt8Var, byte b) {
        this.a = b;
        this.b = xt8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xt8 xt8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xt8Var.H2.getLayoutParams().height = nm.Y1(floatValue, xt8Var.I2[0].getHeight(), xt8Var.I2[1].getHeight());
                xt8Var.H2.requestLayout();
                return;
            default:
                xt8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xt8Var.c.invalidate();
                return;
        }
    }
}
