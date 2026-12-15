package defpackage;

import android.animation.ValueAnimator;
public final class el6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lo6 b;

    public el6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lo6Var.c.setAlpha(floatValue);
                lo6Var.c.setTranslationY((1.0f - floatValue) * bm.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lo6Var.c.setAlpha(floatValue2);
                lo6Var.c.setTranslationY((1.0f - floatValue2) * bm.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                lo6Var.W.setScaleX(f);
                lo6Var.W.setScaleY(f);
                lo6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
