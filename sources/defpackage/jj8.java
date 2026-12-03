package defpackage;

import android.animation.ValueAnimator;
public final class jj8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lj8 b;

    public jj8(lj8 lj8Var, byte b) {
        this.a = b;
        this.b = lj8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lj8 lj8Var = this.b;
        switch (b) {
            case 0:
                lj8Var.getClass();
                lj8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj8Var.invalidate();
                return;
            default:
                lj8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj8Var.invalidate();
                return;
        }
    }
}
