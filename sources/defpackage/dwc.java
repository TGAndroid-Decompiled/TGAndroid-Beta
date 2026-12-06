package defpackage;

import android.animation.ValueAnimator;
public final class dwc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fwc b;

    public dwc(fwc fwcVar, byte b) {
        this.a = b;
        this.b = fwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fwc fwcVar = this.b;
        switch (b) {
            case 0:
                fwcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fwcVar.k.invalidate();
                if (fwcVar.n > 1.0f && fwcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(ul.M(12.0f), 0);
                    fwcVar.r = ofInt;
                    ofInt.addUpdateListener(new dwc(fwcVar, (byte) 2));
                    fwcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    fwcVar.r.start();
                    return;
                }
                return;
            case 1:
                fwcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fwcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (fwcVar.i <= fwcVar.o / 2) {
                    intValue = -intValue;
                }
                fwcVar.p = intValue;
                fwcVar.k.invalidate();
                return;
        }
    }
}
