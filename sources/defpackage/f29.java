package defpackage;

import android.animation.ValueAnimator;
public final class f29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j29 b;

    public f29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.H2.getLayoutParams().height = an.Y1(floatValue, j29Var.I2[0].getHeight(), j29Var.I2[1].getHeight());
                j29Var.H2.requestLayout();
                return;
            default:
                j29Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.c.invalidate();
                return;
        }
    }
}
