package defpackage;

import android.animation.ValueAnimator;
public final class lx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ny0 b;

    public lx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ny0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ny0Var.h();
                return;
            default:
                ny0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
