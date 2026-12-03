package defpackage;

import android.animation.ValueAnimator;
public final class bq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dq4 b;

    public bq4(dq4 dq4Var, byte b) {
        this.a = b;
        this.b = dq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dq4 dq4Var = this.b;
        switch (b) {
            case 0:
                dq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq4Var.invalidate();
                return;
            case 1:
                dq4Var.getClass();
                dq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dq4Var.invalidate();
                return;
            default:
                dq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq4Var.invalidate();
                return;
        }
    }
}
