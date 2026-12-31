package defpackage;

import android.animation.ValueAnimator;
public final class pq8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sq8 b;

    public pq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.H2.getLayoutParams().height = pm.Y1(floatValue, sq8Var.I2[0].getHeight(), sq8Var.I2[1].getHeight());
                sq8Var.H2.requestLayout();
                return;
            default:
                sq8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.c.invalidate();
                return;
        }
    }
}
