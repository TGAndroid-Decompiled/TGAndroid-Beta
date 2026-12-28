package defpackage;

import android.animation.ValueAnimator;
public final class d49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j49 b;

    public d49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                j49Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j49Var.e();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j49Var.U = floatValue;
                j49Var.r.setUseGyroscope(floatValue);
                return;
        }
    }
}
