package defpackage;

import android.animation.ValueAnimator;
public final class kc8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zd8 b;

    public kc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                zd8Var.h2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zd8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zd8Var.T2 = floatValue;
                zd8Var.R2.setTransitionProgress(floatValue);
                return;
            default:
                zd8Var.x0(valueAnimator);
                return;
        }
    }
}
