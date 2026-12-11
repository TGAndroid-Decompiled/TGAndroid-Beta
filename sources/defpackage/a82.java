package defpackage;

import android.animation.ValueAnimator;
public final class a82 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v82 b;

    public a82(v82 v82Var, byte b) {
        this.a = b;
        this.b = v82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                v82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
