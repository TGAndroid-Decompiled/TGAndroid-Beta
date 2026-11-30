package defpackage;

import android.animation.ValueAnimator;
public final class hg8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jg8 b;

    public hg8(jg8 jg8Var, byte b) {
        this.a = b;
        this.b = jg8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 0:
                jg8Var.getClass();
                jg8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg8Var.invalidate();
                return;
            default:
                jg8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg8Var.invalidate();
                return;
        }
    }
}
