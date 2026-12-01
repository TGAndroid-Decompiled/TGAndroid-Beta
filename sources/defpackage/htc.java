package defpackage;

import android.animation.ValueAnimator;
public final class htc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jtc b;

    public htc(jtc jtcVar, byte b) {
        this.a = b;
        this.b = jtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jtc jtcVar = this.b;
        switch (b) {
            case 0:
                jtcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jtcVar.k.invalidate();
                if (jtcVar.n > 1.0f && jtcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(gl.M(12.0f), 0);
                    jtcVar.r = ofInt;
                    ofInt.addUpdateListener(new htc(jtcVar, (byte) 2));
                    jtcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jtcVar.r.start();
                    return;
                }
                return;
            case 1:
                jtcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jtcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jtcVar.i <= jtcVar.o / 2) {
                    intValue = -intValue;
                }
                jtcVar.p = intValue;
                jtcVar.k.invalidate();
                return;
        }
    }
}
