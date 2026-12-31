package defpackage;

import android.animation.ValueAnimator;
public final class pp4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rp4 b;

    public pp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rp4Var.invalidate();
                return;
            case 1:
                rp4Var.getClass();
                rp4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                rp4Var.invalidate();
                return;
            default:
                rp4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rp4Var.invalidate();
                return;
        }
    }
}
