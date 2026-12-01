package defpackage;

import android.animation.ValueAnimator;
public final class i98 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ya8 b;

    public i98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                ya8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ya8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ya8Var.j3 = floatValue;
                ya8Var.h3.setTransitionProgress(floatValue);
                return;
            default:
                ya8Var.D0(valueAnimator);
                return;
        }
    }
}
