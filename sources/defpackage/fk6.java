package defpackage;

import android.animation.ValueAnimator;
public final class fk6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nn6 b;

    public fk6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nn6Var.c.setAlpha(floatValue);
                nn6Var.c.setTranslationY((1.0f - floatValue) * am.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nn6Var.c.setAlpha(floatValue2);
                nn6Var.c.setTranslationY((1.0f - floatValue2) * am.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                nn6Var.W.setScaleX(f);
                nn6Var.W.setScaleY(f);
                nn6Var.W.setAlpha(floatValue3);
                return;
        }
    }
}
