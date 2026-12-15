package defpackage;

import android.animation.ValueAnimator;
public final class o46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j56 b;

    public o46(j56 j56Var, byte b) {
        this.a = b;
        this.b = j56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j56 j56Var = this.b;
        switch (b) {
            case 0:
                j56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                j56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
