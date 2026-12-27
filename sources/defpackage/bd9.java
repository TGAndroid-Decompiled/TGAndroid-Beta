package defpackage;

import android.animation.ValueAnimator;
public final class bd9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gd9 b;

    public bd9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd9Var.U = floatValue;
                gd9Var.r.setUseGyroscope(floatValue);
                return;
            default:
                gd9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd9Var.e();
                return;
        }
    }
}
