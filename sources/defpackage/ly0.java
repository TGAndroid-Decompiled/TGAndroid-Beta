package defpackage;

import android.animation.ValueAnimator;
public final class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nz0 b;

    public ly0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                nz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nz0Var.h();
                return;
            default:
                nz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
