package defpackage;

import android.animation.ValueAnimator;
public final class gr4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ir4 b;

    public gr4(ir4 ir4Var, byte b) {
        this.a = b;
        this.b = ir4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ir4 ir4Var = this.b;
        switch (b) {
            case 0:
                ir4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir4Var.invalidate();
                return;
            case 1:
                ir4Var.getClass();
                ir4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ir4Var.invalidate();
                return;
            default:
                ir4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir4Var.invalidate();
                return;
        }
    }
}
