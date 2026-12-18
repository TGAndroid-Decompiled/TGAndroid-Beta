package defpackage;

import android.animation.ValueAnimator;
public final class v09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z09 b;

    public v09(z09 z09Var, byte b) {
        this.a = b;
        this.b = z09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z09 z09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z09Var.H2.getLayoutParams().height = cm.X1(floatValue, z09Var.I2[0].getHeight(), z09Var.I2[1].getHeight());
                z09Var.H2.requestLayout();
                return;
            default:
                z09Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z09Var.c.invalidate();
                return;
        }
    }
}
