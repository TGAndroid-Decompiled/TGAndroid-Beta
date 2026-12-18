package defpackage;

import android.animation.ValueAnimator;
public final class ekb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hkb b;

    public ekb(hkb hkbVar, byte b) {
        this.a = b;
        this.b = hkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hkb hkbVar = this.b;
        switch (b) {
            case 0:
                hkbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hkbVar.invalidate();
                return;
            case 1:
                hkbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                hkbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hkbVar.invalidate();
                return;
        }
    }
}
