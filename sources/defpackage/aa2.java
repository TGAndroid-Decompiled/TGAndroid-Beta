package defpackage;

import android.animation.ValueAnimator;
public final class aa2 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final va2 b;

    public aa2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                va2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
