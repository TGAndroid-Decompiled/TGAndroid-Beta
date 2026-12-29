package defpackage;

import android.animation.ValueAnimator;
public final class fcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final icb b;

    public fcb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.invalidate();
                return;
            case 1:
                icbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                icbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.invalidate();
                return;
        }
    }
}
