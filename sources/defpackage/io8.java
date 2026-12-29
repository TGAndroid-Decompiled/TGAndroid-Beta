package defpackage;

import android.animation.ValueAnimator;
public final class io8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ko8 b;

    public io8(ko8 ko8Var, byte b) {
        this.a = b;
        this.b = ko8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ko8 ko8Var = this.b;
        switch (b) {
            case 0:
                ko8Var.getClass();
                ko8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko8Var.invalidate();
                return;
            default:
                ko8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ko8Var.invalidate();
                return;
        }
    }
}
