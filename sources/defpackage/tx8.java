package defpackage;

import android.animation.ValueAnimator;
public final class tx8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yx8 b;

    public tx8(yx8 yx8Var, byte b) {
        this.a = b;
        this.b = yx8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yx8 yx8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx8Var.R = floatValue;
                yx8Var.r.setUseGyroscope(floatValue);
                return;
            default:
                yx8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx8Var.e();
                return;
        }
    }
}
