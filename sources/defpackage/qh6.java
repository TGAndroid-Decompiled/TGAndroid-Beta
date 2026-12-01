package defpackage;

import android.animation.ValueAnimator;
public final class qh6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xk6 b;

    public qh6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk6Var.c.setAlpha(floatValue);
                xk6Var.c.setTranslationY((1.0f - floatValue) * gl.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk6Var.c.setAlpha(floatValue2);
                xk6Var.c.setTranslationY((1.0f - floatValue2) * gl.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                xk6Var.W.setScaleX(f);
                xk6Var.W.setScaleY(f);
                xk6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
