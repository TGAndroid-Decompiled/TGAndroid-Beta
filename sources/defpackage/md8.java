package defpackage;

import android.animation.ValueAnimator;
public final class md8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bf8 b;

    public md8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf8Var.U2 = floatValue;
                bf8Var.S2.setTransitionProgress(floatValue);
                return;
            default:
                bf8Var.x0(valueAnimator);
                return;
        }
    }
}
