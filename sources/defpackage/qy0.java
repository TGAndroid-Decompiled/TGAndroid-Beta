package defpackage;

import android.animation.ValueAnimator;
public final class qy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sz0 b;

    public qy0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                sz0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sz0Var.h();
                return;
            default:
                sz0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
