package defpackage;

import android.animation.ValueAnimator;
public final class ur6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ev6 b;

    public ur6(ev6 ev6Var, byte b) {
        this.a = b;
        this.b = ev6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev6Var.c.setAlpha(floatValue);
                ev6Var.c.setTranslationY((1.0f - floatValue) * cn.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev6Var.c.setAlpha(floatValue2);
                ev6Var.c.setTranslationY((1.0f - floatValue2) * cn.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                ev6Var.Z.setScaleX(f);
                ev6Var.Z.setScaleY(f);
                ev6Var.Z.setAlpha(floatValue3);
                return;
        }
    }
}
