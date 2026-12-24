package defpackage;

import android.animation.ValueAnimator;
public final class j29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n29 b;

    public j29(n29 n29Var, byte b) {
        this.a = b;
        this.b = n29Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n29 n29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n29Var.H2.getLayoutParams().height = cn.Y1(floatValue, n29Var.I2[0].getHeight(), n29Var.I2[1].getHeight());
                n29Var.H2.requestLayout();
                return;
            default:
                n29Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n29Var.c.invalidate();
                return;
        }
    }
}
