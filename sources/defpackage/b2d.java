package defpackage;

import android.animation.ValueAnimator;
public final class b2d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d2d b;

    public b2d(d2d d2dVar, byte b) {
        this.a = b;
        this.b = d2dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d2d d2dVar = this.b;
        switch (b) {
            case 0:
                d2dVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d2dVar.k.invalidate();
                if (d2dVar.n > 1.0f && d2dVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    d2dVar.r = ofInt;
                    ofInt.addUpdateListener(new b2d(d2dVar, (byte) 2));
                    d2dVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    d2dVar.r.start();
                    return;
                }
                return;
            case 1:
                d2dVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                d2dVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (d2dVar.i <= d2dVar.o / 2) {
                    intValue = -intValue;
                }
                d2dVar.p = intValue;
                d2dVar.k.invalidate();
                return;
        }
    }
}
