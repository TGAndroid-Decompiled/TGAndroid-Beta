package defpackage;

import android.animation.ValueAnimator;
public final class fc9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kc9 b;

    public fc9(kc9 kc9Var, byte b) {
        this.a = b;
        this.b = kc9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kc9 kc9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc9Var.U = floatValue;
                kc9Var.r.setUseGyroscope(floatValue);
                return;
            default:
                kc9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc9Var.e();
                return;
        }
    }
}
