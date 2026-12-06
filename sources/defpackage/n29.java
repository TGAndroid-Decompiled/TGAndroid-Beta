package defpackage;

import android.animation.ValueAnimator;
public final class n29 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s29 b;

    public n29(s29 s29Var, byte b) {
        this.a = b;
        this.b = s29Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s29 s29Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s29Var.R = floatValue;
                s29Var.r.setUseGyroscope(floatValue);
                return;
            default:
                s29Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s29Var.e();
                return;
        }
    }
}
