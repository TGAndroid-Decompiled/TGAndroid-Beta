package defpackage;

import android.animation.ValueAnimator;
public final class ox8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xx8 b;

    public ox8(xx8 xx8Var, byte b) {
        this.a = b;
        this.b = xx8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xx8 xx8Var = this.b;
        switch (b) {
            case 0:
                xx8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xx8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
