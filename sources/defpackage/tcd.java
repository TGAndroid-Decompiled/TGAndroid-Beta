package defpackage;

import android.animation.ValueAnimator;
public final class tcd implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ied b;

    public tcd(ied iedVar, byte b) {
        this.a = b;
        this.b = iedVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                iedVar.a1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                iedVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iedVar.j1();
                return;
        }
    }
}
