package defpackage;

import android.animation.ValueAnimator;
public final class st8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ut8 b;

    public st8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.getClass();
                ut8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut8Var.invalidate();
                return;
            default:
                ut8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut8Var.invalidate();
                return;
        }
    }
}
