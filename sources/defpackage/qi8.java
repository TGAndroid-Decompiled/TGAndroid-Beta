package defpackage;

import android.animation.ValueAnimator;
public final class qi8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final si8 b;

    public qi8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.getClass();
                si8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                si8Var.invalidate();
                return;
            default:
                si8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                si8Var.invalidate();
                return;
        }
    }
}
