package defpackage;

import android.animation.ValueAnimator;
public final class c09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h09 b;

    public c09(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h09Var.R = floatValue;
                h09Var.r.setUseGyroscope(floatValue);
                return;
            default:
                h09Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h09Var.e();
                return;
        }
    }
}
