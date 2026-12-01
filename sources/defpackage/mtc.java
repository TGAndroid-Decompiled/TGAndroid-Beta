package defpackage;

import android.animation.ValueAnimator;
public final class mtc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final otc b;

    public mtc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                otcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                otcVar.k.invalidate();
                if (otcVar.n > 1.0f && otcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    otcVar.r = ofInt;
                    ofInt.addUpdateListener(new mtc(otcVar, (byte) 2));
                    otcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    otcVar.r.start();
                    return;
                }
                return;
            case 1:
                otcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                otcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (otcVar.i <= otcVar.o / 2) {
                    intValue = -intValue;
                }
                otcVar.p = intValue;
                otcVar.k.invalidate();
                return;
        }
    }
}
