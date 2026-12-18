package defpackage;

import android.animation.ValueAnimator;
public final class dv4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fv4 b;

    public dv4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fv4 fv4Var = this.b;
        switch (b) {
            case 0:
                fv4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fv4Var.invalidate();
                return;
            case 1:
                fv4Var.getClass();
                fv4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fv4Var.invalidate();
                return;
            default:
                fv4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fv4Var.invalidate();
                return;
        }
    }
}
