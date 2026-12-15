package defpackage;

import android.animation.ValueAnimator;
public final class m46 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h56 b;

    public m46(h56 h56Var, byte b) {
        this.a = b;
        this.b = h56Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                h56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                h56Var.K1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
