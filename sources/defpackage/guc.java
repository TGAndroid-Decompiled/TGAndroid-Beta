package defpackage;

import android.animation.ValueAnimator;
public final class guc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iuc b;

    public guc(iuc iucVar, byte b) {
        this.a = b;
        this.b = iucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iuc iucVar = this.b;
        switch (b) {
            case 0:
                iucVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iucVar.k.invalidate();
                if (iucVar.n > 1.0f && iucVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(ol.M(12.0f), 0);
                    iucVar.r = ofInt;
                    ofInt.addUpdateListener(new guc(iucVar, (byte) 2));
                    iucVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    iucVar.r.start();
                    return;
                }
                return;
            case 1:
                iucVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                iucVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (iucVar.i <= iucVar.o / 2) {
                    intValue = -intValue;
                }
                iucVar.p = intValue;
                iucVar.k.invalidate();
                return;
        }
    }
}
