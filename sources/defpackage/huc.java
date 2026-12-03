package defpackage;

import android.animation.ValueAnimator;
public final class huc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final juc b;

    public huc(juc jucVar, byte b) {
        this.a = b;
        this.b = jucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        juc jucVar = this.b;
        switch (b) {
            case 0:
                jucVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.k.invalidate();
                if (jucVar.n > 1.0f && jucVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pl.M(12.0f), 0);
                    jucVar.r = ofInt;
                    ofInt.addUpdateListener(new huc(jucVar, (byte) 2));
                    jucVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jucVar.r.start();
                    return;
                }
                return;
            case 1:
                jucVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jucVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jucVar.i <= jucVar.o / 2) {
                    intValue = -intValue;
                }
                jucVar.p = intValue;
                jucVar.k.invalidate();
                return;
        }
    }
}
