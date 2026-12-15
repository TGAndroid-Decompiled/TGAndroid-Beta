package defpackage;

import android.animation.ValueAnimator;
public final class sd8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hf8 b;

    public sd8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                hf8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf8Var.U2 = floatValue;
                hf8Var.S2.setTransitionProgress(floatValue);
                return;
            default:
                hf8Var.x0(valueAnimator);
                return;
        }
    }
}
