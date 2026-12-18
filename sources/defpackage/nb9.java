package defpackage;

import android.animation.ValueAnimator;
public final class nb9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sb9 b;

    public nb9(sb9 sb9Var, byte b) {
        this.a = b;
        this.b = sb9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sb9 sb9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb9Var.U = floatValue;
                sb9Var.r.setUseGyroscope(floatValue);
                return;
            default:
                sb9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb9Var.e();
                return;
        }
    }
}
