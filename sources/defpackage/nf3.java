package defpackage;

import android.animation.ValueAnimator;
public final class nf3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xf3 b;

    public nf3(xf3 xf3Var, byte b) {
        this.a = b;
        this.b = xf3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xf3 xf3Var = this.b;
        switch (b) {
            case 0:
                xf3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3Var.invalidate();
                return;
            case 1:
                xf3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3Var.invalidate();
                return;
            default:
                xf3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf3Var.invalidate();
                return;
        }
    }
}
