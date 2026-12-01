package defpackage;

import android.animation.ValueAnimator;
public final class e98 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ua8 b;

    public e98(ua8 ua8Var, byte b) {
        this.a = b;
        this.b = ua8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ua8 ua8Var = this.b;
        switch (b) {
            case 0:
                ua8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ua8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ua8Var.j3 = floatValue;
                ua8Var.h3.setTransitionProgress(floatValue);
                return;
            default:
                ua8Var.D0(valueAnimator);
                return;
        }
    }
}
