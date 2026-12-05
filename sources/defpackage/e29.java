package defpackage;

import android.animation.ValueAnimator;
public final class e29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j29 b;

    public e29(j29 j29Var, byte b) {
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
                j29Var.R = floatValue;
                j29Var.r.setUseGyroscope(floatValue);
                return;
            default:
                j29Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j29Var.e();
                return;
        }
    }
}
