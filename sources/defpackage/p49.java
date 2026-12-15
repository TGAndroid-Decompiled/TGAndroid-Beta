package defpackage;

import android.animation.ValueAnimator;
public final class p49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u49 b;

    public p49(u49 u49Var, byte b) {
        this.a = b;
        this.b = u49Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u49 u49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u49Var.R = floatValue;
                u49Var.r.setUseGyroscope(floatValue);
                return;
            default:
                u49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u49Var.e();
                return;
        }
    }
}
