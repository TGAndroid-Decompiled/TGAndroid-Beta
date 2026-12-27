package defpackage;

import android.animation.ValueAnimator;
public final class jy8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sy8 b;

    public jy8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                sy8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
