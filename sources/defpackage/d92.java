package defpackage;

import android.animation.ValueAnimator;
public final class d92 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final y92 b;

    public d92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                y92Var.T.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
