package defpackage;

import android.animation.ValueAnimator;
public final class ax0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cy0 b;

    public ax0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                cy0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cy0Var.h();
                return;
            default:
                cy0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
