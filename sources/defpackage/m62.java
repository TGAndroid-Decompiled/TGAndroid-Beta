package defpackage;

import android.animation.ValueAnimator;
public final class m62 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g72 b;

    public m62(g72 g72Var, byte b) {
        this.a = b;
        this.b = g72Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.F.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                g72Var.F.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
