package defpackage;

import android.animation.ValueAnimator;
public final class dq4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fq4 b;

    public dq4(fq4 fq4Var, byte b) {
        this.a = b;
        this.b = fq4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fq4 fq4Var = this.b;
        switch (b) {
            case 0:
                fq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq4Var.invalidate();
                return;
            case 1:
                fq4Var.getClass();
                fq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fq4Var.invalidate();
                return;
            default:
                fq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq4Var.invalidate();
                return;
        }
    }
}
