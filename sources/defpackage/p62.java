package defpackage;

import android.animation.ValueAnimator;
public final class p62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i72 b;

    public p62(i72 i72Var, byte b) {
        this.a = b;
        this.b = i72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                i72Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
