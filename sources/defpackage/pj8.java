package defpackage;

import android.animation.ValueAnimator;
public final class pj8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yj8 b;

    public pj8(yj8 yj8Var, byte b) {
        this.a = b;
        this.b = yj8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yj8 yj8Var = this.b;
        switch (b) {
            case 0:
                yj8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                yj8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
