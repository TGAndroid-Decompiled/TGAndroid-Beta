package defpackage;

import android.animation.ValueAnimator;
public final class t49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y49 b;

    public t49(y49 y49Var, byte b) {
        this.a = b;
        this.b = y49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y49 y49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y49Var.R = floatValue;
                y49Var.r.setUseGyroscope(floatValue);
                return;
            default:
                y49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y49Var.e();
                return;
        }
    }
}
