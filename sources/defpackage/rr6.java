package defpackage;

import android.animation.ValueAnimator;
public final class rr6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bv6 b;

    public rr6(bv6 bv6Var, byte b) {
        this.a = b;
        this.b = bv6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bv6Var.c.setAlpha(floatValue);
                bv6Var.c.setTranslationY((1.0f - floatValue) * cn.M(230.0f));
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bv6Var.c.setAlpha(floatValue2);
                bv6Var.c.setTranslationY((1.0f - floatValue2) * cn.M(230.0f));
                return;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                bv6Var.Z.setScaleX(f);
                bv6Var.Z.setScaleY(f);
                bv6Var.Z.setAlpha(floatValue3);
                return;
        }
    }
}
