package defpackage;

import android.animation.ValueAnimator;
public final class n39 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final s39 b;

    public n39(s39 s39Var, byte b) {
        this.a = b;
        this.b = s39Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s39 s39Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s39Var.R = floatValue;
                s39Var.r.setUseGyroscope(floatValue);
                return;
            default:
                s39Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s39Var.e();
                return;
        }
    }
}
