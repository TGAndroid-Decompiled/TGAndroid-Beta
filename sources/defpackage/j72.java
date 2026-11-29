package defpackage;

import android.animation.ValueAnimator;
public final class j72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d82 b;

    public j72(d82 d82Var, byte b) {
        this.a = b;
        this.b = d82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.F.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                d82Var.F.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
