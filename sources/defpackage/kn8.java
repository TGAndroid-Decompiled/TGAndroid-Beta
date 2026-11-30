package defpackage;

import android.animation.ValueAnimator;
public final class kn8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final on8 b;

    public kn8(on8 on8Var, byte b) {
        this.a = b;
        this.b = on8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        on8 on8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on8Var.I2.getLayoutParams().height = gl.V1(floatValue, on8Var.J2[0].getHeight(), on8Var.J2[1].getHeight());
                on8Var.I2.requestLayout();
                return;
            default:
                on8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on8Var.c.invalidate();
                return;
        }
    }
}
