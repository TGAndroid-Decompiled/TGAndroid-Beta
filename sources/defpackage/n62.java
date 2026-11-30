package defpackage;

import android.animation.ValueAnimator;
public final class n62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h72 b;

    public n62(h72 h72Var, byte b) {
        this.a = b;
        this.b = h72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h72 h72Var = this.b;
        switch (b) {
            case 0:
                h72Var.F.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                h72Var.F.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
