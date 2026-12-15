package defpackage;

import android.animation.ValueAnimator;
public final class s49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final x49 b;

    public s49(x49 x49Var, byte b) {
        this.a = b;
        this.b = x49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x49Var.R = floatValue;
                x49Var.r.setUseGyroscope(floatValue);
                return;
            default:
                x49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x49Var.e();
                return;
        }
    }
}
