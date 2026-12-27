package defpackage;

import android.animation.ValueAnimator;
public final class va6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rb6 b;

    public va6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                rb6Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                rb6Var.O1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
