package defpackage;

import android.animation.ValueAnimator;
public final class so8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wo8 b;

    public so8(wo8 wo8Var, byte b) {
        this.a = b;
        this.b = wo8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wo8 wo8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo8Var.I2.getLayoutParams().height = hl.V1(floatValue, wo8Var.J2[0].getHeight(), wo8Var.J2[1].getHeight());
                wo8Var.I2.requestLayout();
                return;
            default:
                wo8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo8Var.c.invalidate();
                return;
        }
    }
}
