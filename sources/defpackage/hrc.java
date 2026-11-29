package defpackage;

import android.animation.ValueAnimator;
public final class hrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jrc b;

    public hrc(jrc jrcVar, byte b) {
        this.a = b;
        this.b = jrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jrc jrcVar = this.b;
        switch (b) {
            case 0:
                jrcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jrcVar.k.invalidate();
                if (jrcVar.n > 1.0f && jrcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(hm.L(12.0f), 0);
                    jrcVar.r = ofInt;
                    ofInt.addUpdateListener(new hrc(jrcVar, (byte) 2));
                    jrcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jrcVar.r.start();
                    return;
                }
                return;
            case 1:
                jrcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jrcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jrcVar.i <= jrcVar.o / 2) {
                    intValue = -intValue;
                }
                jrcVar.p = intValue;
                jrcVar.k.invalidate();
                return;
        }
    }
}
