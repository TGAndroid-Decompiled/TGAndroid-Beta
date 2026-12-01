package defpackage;

import android.animation.ValueAnimator;
public final class g09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l09 b;

    public g09(l09 l09Var, byte b) {
        this.a = b;
        this.b = l09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l09 l09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l09Var.R = floatValue;
                l09Var.r.setUseGyroscope(floatValue);
                return;
            default:
                l09Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l09Var.e();
                return;
        }
    }
}
