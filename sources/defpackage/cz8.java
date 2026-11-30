package defpackage;

import android.animation.ValueAnimator;
public final class cz8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hz8 b;

    public cz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz8Var.R = floatValue;
                hz8Var.r.setUseGyroscope(floatValue);
                return;
            default:
                hz8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz8Var.e();
                return;
        }
    }
}
