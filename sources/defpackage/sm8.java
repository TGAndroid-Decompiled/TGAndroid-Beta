package defpackage;

import android.animation.ValueAnimator;
public final class sm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bn8 b;

    public sm8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bn8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
