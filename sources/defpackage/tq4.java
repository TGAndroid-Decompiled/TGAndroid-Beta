package defpackage;

import android.animation.ValueAnimator;
public final class tq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vq4 b;

    public tq4(vq4 vq4Var, byte b) {
        this.a = b;
        this.b = vq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vq4 vq4Var = this.b;
        switch (b) {
            case 0:
                vq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq4Var.invalidate();
                return;
            case 1:
                vq4Var.getClass();
                vq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vq4Var.invalidate();
                return;
            default:
                vq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq4Var.invalidate();
                return;
        }
    }
}
