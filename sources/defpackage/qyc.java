package defpackage;

import android.animation.ValueAnimator;
public final class qyc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final syc b;

    public qyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sycVar.k.invalidate();
                if (sycVar.n > 1.0f && sycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    sycVar.r = ofInt;
                    ofInt.addUpdateListener(new qyc(sycVar, (byte) 2));
                    sycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    sycVar.r.start();
                    return;
                }
                return;
            case 1:
                sycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sycVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (sycVar.i <= sycVar.o / 2) {
                    intValue = -intValue;
                }
                sycVar.p = intValue;
                sycVar.k.invalidate();
                return;
        }
    }
}
