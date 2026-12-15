package defpackage;

import android.animation.ValueAnimator;
public final class m48 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r58 b;

    public m48(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                r58Var.U1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r58Var.C1 = floatValue;
                r58Var.A1.setTransitionProgress(floatValue);
                return;
        }
    }
}
