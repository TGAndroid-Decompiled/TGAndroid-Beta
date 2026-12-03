package defpackage;

import android.animation.ValueAnimator;
public final class v72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p82 b;

    public v72(p82 p82Var, byte b) {
        this.a = b;
        this.b = p82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                p82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
