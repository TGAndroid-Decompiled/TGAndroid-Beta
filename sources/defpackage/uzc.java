package defpackage;

import android.animation.ValueAnimator;
public final class uzc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k1d b;

    public uzc(k1d k1dVar, byte b) {
        this.a = b;
        this.b = k1dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                k1dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                k1dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k1dVar.c1();
                return;
        }
    }
}
