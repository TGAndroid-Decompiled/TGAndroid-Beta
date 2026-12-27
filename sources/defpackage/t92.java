package defpackage;

import android.animation.ValueAnimator;
public final class t92 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oa2 b;

    public t92(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                oa2Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
