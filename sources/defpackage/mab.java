package defpackage;

import android.animation.ValueAnimator;
public final class mab implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pab b;

    public mab(pab pabVar, byte b) {
        this.a = b;
        this.b = pabVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pab pabVar = this.b;
        switch (b) {
            case 0:
                pabVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pabVar.invalidate();
                return;
            case 1:
                pabVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                pabVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pabVar.invalidate();
                return;
        }
    }
}
