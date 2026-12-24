package defpackage;

import android.animation.ValueAnimator;
public final class pbd implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rbd b;

    public pbd(rbd rbdVar, byte b) {
        this.a = b;
        this.b = rbdVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rbd rbdVar = this.b;
        switch (b) {
            case 0:
                rbdVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rbdVar.k.invalidate();
                if (rbdVar.n > 1.0f && rbdVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(cn.M(12.0f), 0);
                    rbdVar.r = ofInt;
                    ofInt.addUpdateListener(new pbd(rbdVar, (byte) 2));
                    rbdVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    rbdVar.r.start();
                    return;
                }
                return;
            case 1:
                rbdVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rbdVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (rbdVar.i <= rbdVar.o / 2) {
                    intValue = -intValue;
                }
                rbdVar.p = intValue;
                rbdVar.k.invalidate();
                return;
        }
    }
}
