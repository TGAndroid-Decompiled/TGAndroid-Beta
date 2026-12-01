package defpackage;

import android.animation.ValueAnimator;
public final class f09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k09 b;

    public f09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k09Var.R = floatValue;
                k09Var.r.setUseGyroscope(floatValue);
                return;
            default:
                k09Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k09Var.e();
                return;
        }
    }
}
