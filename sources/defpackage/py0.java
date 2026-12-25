package defpackage;

import android.animation.ValueAnimator;
public final class py0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rz0 b;

    public py0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                rz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rz0Var.h();
                return;
            default:
                rz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
