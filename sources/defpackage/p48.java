package defpackage;

import android.animation.ValueAnimator;
public final class p48 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u58 b;

    public p48(u58 u58Var, byte b) {
        this.a = b;
        this.b = u58Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                u58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                u58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u58Var.C1 = floatValue;
                u58Var.A1.setTransitionProgress(floatValue);
                return;
        }
    }
}
