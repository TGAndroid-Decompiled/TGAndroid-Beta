package defpackage;

import android.animation.ValueAnimator;
public final class ph8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rh8 b;

    public ph8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.getClass();
                rh8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh8Var.invalidate();
                return;
            default:
                rh8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh8Var.invalidate();
                return;
        }
    }
}
