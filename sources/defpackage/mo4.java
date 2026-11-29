package defpackage;

import android.animation.ValueAnimator;
public final class mo4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oo4 b;

    public mo4(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                oo4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                return;
            case 1:
                oo4Var.getClass();
                oo4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                oo4Var.invalidate();
                return;
            default:
                oo4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                return;
        }
    }
}
