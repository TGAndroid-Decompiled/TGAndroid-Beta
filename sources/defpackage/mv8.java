package defpackage;

import android.animation.ValueAnimator;
public final class mv8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pv8 b;

    public mv8(pv8 pv8Var, byte b) {
        this.a = b;
        this.b = pv8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pv8 pv8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv8Var.H2.getLayoutParams().height = nm.Y1(floatValue, pv8Var.I2[0].getHeight(), pv8Var.I2[1].getHeight());
                pv8Var.H2.requestLayout();
                return;
            default:
                pv8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv8Var.c.invalidate();
                return;
        }
    }
}
