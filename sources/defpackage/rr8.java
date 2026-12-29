package defpackage;

import android.animation.ValueAnimator;
public final class rr8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final as8 b;

    public rr8(as8 as8Var, byte b) {
        this.a = b;
        this.b = as8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        as8 as8Var = this.b;
        switch (b) {
            case 0:
                as8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                as8Var.V.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
