package defpackage;

import android.animation.ValueAnimator;
public final class h98 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xa8 b;

    public h98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xa8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xa8Var.j3 = floatValue;
                xa8Var.h3.setTransitionProgress(floatValue);
                return;
            default:
                xa8Var.D0(valueAnimator);
                return;
        }
    }
}
