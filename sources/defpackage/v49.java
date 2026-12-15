package defpackage;

import android.animation.ValueAnimator;
public final class v49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a59 b;

    public v49(a59 a59Var, byte b) {
        this.a = b;
        this.b = a59Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a59 a59Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a59Var.R = floatValue;
                a59Var.r.setUseGyroscope(floatValue);
                return;
            default:
                a59Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a59Var.e();
                return;
        }
    }
}
