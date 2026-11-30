package defpackage;

import android.animation.ValueAnimator;
public final class g06 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b16 b;

    public g06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                b16Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                b16Var.Z1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
