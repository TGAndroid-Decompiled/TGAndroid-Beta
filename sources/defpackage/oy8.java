package defpackage;

import android.animation.ValueAnimator;
public final class oy8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xy8 b;

    public oy8(xy8 xy8Var, byte b) {
        this.a = b;
        this.b = xy8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xy8 xy8Var = this.b;
        switch (b) {
            case 0:
                xy8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xy8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
