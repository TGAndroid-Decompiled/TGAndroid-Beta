package defpackage;

import android.animation.ValueAnimator;
public final class pd8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ef8 b;

    public pd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ef8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ef8Var.U2 = floatValue;
                ef8Var.S2.setTransitionProgress(floatValue);
                return;
            default:
                ef8Var.x0(valueAnimator);
                return;
        }
    }
}
