package defpackage;

import android.animation.ValueAnimator;
public final class szc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i1d b;

    public szc(i1d i1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                i1dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                i1dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i1dVar.c1();
                return;
        }
    }
}
