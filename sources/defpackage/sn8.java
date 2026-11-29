package defpackage;

import android.animation.ValueAnimator;
public final class sn8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wn8 b;

    public sn8(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.I2.getLayoutParams().height = hm.U1(floatValue, wn8Var.J2[0].getHeight(), wn8Var.J2[1].getHeight());
                wn8Var.I2.requestLayout();
                return;
            default:
                wn8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.c.invalidate();
                return;
        }
    }
}
