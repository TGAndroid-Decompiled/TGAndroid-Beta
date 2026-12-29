package defpackage;

import android.animation.ValueAnimator;
public final class ff8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tg8 b;

    public ff8(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        switch (b) {
            case 0:
                tg8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg8Var.X2 = floatValue;
                tg8Var.V2.setTransitionProgress(floatValue);
                return;
            default:
                tg8Var.x0(valueAnimator);
                return;
        }
    }
}
