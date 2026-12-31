package defpackage;

import android.animation.ValueAnimator;
public final class p09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u09 b;

    public p09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                u09Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u09Var.e();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u09Var.U = floatValue;
                u09Var.r.setUseGyroscope(floatValue);
                return;
        }
    }
}
