package defpackage;

import android.animation.ValueAnimator;
public final class h72 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b82 b;

    public h72(b82 b82Var, byte b) {
        this.a = b;
        this.b = b82Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                b82Var.Q.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
