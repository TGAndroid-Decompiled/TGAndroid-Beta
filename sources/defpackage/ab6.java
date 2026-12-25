package defpackage;

import android.animation.ValueAnimator;
public final class ab6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wb6 b;

    public ab6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                wb6Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
