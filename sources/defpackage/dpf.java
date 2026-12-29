package defpackage;

import android.animation.ValueAnimator;
public final class dpf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final epf b;

    public dpf(epf epfVar, byte b) {
        this.a = b;
        this.b = epfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        epf epfVar = this.b;
        switch (b) {
            case 0:
                epfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                epfVar.k.invalidate();
                if (epfVar.n > 1.0f && epfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(nm.M(12.0f), 0);
                    epfVar.r = ofInt;
                    ofInt.addUpdateListener(new dpf(epfVar, (byte) 2));
                    epfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    epfVar.r.start();
                    return;
                }
                return;
            case 1:
                epfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                epfVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (epfVar.i <= epfVar.o / 2) {
                    intValue = -intValue;
                }
                epfVar.p = intValue;
                epfVar.k.invalidate();
                return;
        }
    }
}
