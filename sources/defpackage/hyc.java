package defpackage;

import android.animation.ValueAnimator;
public final class hyc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jyc b;

    public hyc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                jycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jycVar.k.invalidate();
                if (jycVar.n > 1.0f && jycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    jycVar.r = ofInt;
                    ofInt.addUpdateListener(new hyc(jycVar, (byte) 2));
                    jycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jycVar.r.start();
                    return;
                }
                return;
            case 1:
                jycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jycVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jycVar.i <= jycVar.o / 2) {
                    intValue = -intValue;
                }
                jycVar.p = intValue;
                jycVar.k.invalidate();
                return;
        }
    }
}
