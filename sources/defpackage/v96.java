package defpackage;

import android.animation.ValueAnimator;
public final class v96 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ra6 b;

    public v96(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.N1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ra6Var.N1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
