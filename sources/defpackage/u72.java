package defpackage;

import android.animation.ValueAnimator;
public final class u72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o82 b;

    public u72(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                o82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
