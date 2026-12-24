package defpackage;

import android.animation.ValueAnimator;
public final class fd9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kd9 b;

    public fd9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kd9 kd9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd9Var.U = floatValue;
                kd9Var.r.setUseGyroscope(floatValue);
                return;
            default:
                kd9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd9Var.e();
                return;
        }
    }
}
