package defpackage;

import android.animation.ValueAnimator;
public final class bl6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final io6 b;

    public bl6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io6Var.c.setAlpha(floatValue);
                io6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io6Var.c.setAlpha(floatValue2);
                io6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                io6Var.W.setScaleX(f);
                io6Var.W.setScaleY(f);
                io6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
