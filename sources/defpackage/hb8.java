package defpackage;

import android.animation.ValueAnimator;
public final class hb8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wc8 b;

    public hb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                wc8Var.B2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc8Var.n3 = floatValue;
                wc8Var.l3.setTransitionProgress(floatValue);
                return;
            default:
                wc8Var.F0(valueAnimator);
                return;
        }
    }
}
