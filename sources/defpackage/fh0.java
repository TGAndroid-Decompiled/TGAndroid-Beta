package defpackage;

import android.animation.ValueAnimator;
public final class fh0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ih0 b;

    public fh0(ih0 ih0Var, byte b) {
        this.a = b;
        this.b = ih0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ih0 ih0Var = this.b;
        switch (b) {
            case 0:
                ih0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0Var.L = true;
                ih0Var.invalidate();
                return;
            case 1:
                ih0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0Var.L = true;
                ih0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0Var.z0 = floatValue;
                ih0Var.x0.setAlpha(floatValue);
                ih0Var.invalidate();
                return;
        }
    }
}
