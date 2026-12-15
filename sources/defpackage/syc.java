package defpackage;

import android.animation.ValueAnimator;
public final class syc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uyc b;

    public syc(uyc uycVar, byte b) {
        this.a = b;
        this.b = uycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uyc uycVar = this.b;
        switch (b) {
            case 0:
                uycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uycVar.k.invalidate();
                if (uycVar.n > 1.0f && uycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    uycVar.r = ofInt;
                    ofInt.addUpdateListener(new syc(uycVar, (byte) 2));
                    uycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    uycVar.r.start();
                    return;
                }
                return;
            case 1:
                uycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uycVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (uycVar.i <= uycVar.o / 2) {
                    intValue = -intValue;
                }
                uycVar.p = intValue;
                uycVar.k.invalidate();
                return;
        }
    }
}
