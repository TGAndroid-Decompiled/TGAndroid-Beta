package defpackage;

import android.animation.ValueAnimator;
public final class of6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vi6 b;

    public of6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi6Var.c.setAlpha(floatValue);
                vi6Var.c.setTranslationY((1.0f - floatValue) * gl.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi6Var.c.setAlpha(floatValue2);
                vi6Var.c.setTranslationY((1.0f - floatValue2) * gl.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                vi6Var.W.setScaleX(f);
                vi6Var.W.setScaleY(f);
                vi6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
