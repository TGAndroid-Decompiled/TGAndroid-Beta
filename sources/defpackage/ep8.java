package defpackage;

import android.animation.ValueAnimator;
public final class ep8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final np8 b;

    public ep8(np8 np8Var, byte b) {
        this.a = b;
        this.b = np8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        np8 np8Var = this.b;
        switch (b) {
            case 0:
                np8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                np8Var.S.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
