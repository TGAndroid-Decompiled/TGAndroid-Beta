package defpackage;

import android.animation.ValueAnimator;
public final class cy8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hy8 b;

    public cy8(hy8 hy8Var, byte b) {
        this.a = b;
        this.b = hy8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hy8 hy8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy8Var.R = floatValue;
                hy8Var.r.setUseGyroscope(floatValue);
                return;
            default:
                hy8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy8Var.e();
                return;
        }
    }
}
