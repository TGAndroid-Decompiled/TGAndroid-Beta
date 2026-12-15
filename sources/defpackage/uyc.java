package defpackage;

import android.animation.ValueAnimator;
public final class uyc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wyc b;

    public uyc(wyc wycVar, byte b) {
        this.a = b;
        this.b = wycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wyc wycVar = this.b;
        switch (b) {
            case 0:
                wycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wycVar.k.invalidate();
                if (wycVar.n > 1.0f && wycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    wycVar.r = ofInt;
                    ofInt.addUpdateListener(new uyc(wycVar, (byte) 2));
                    wycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    wycVar.r.start();
                    return;
                }
                return;
            case 1:
                wycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wycVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (wycVar.i <= wycVar.o / 2) {
                    intValue = -intValue;
                }
                wycVar.p = intValue;
                wycVar.k.invalidate();
                return;
        }
    }
}
