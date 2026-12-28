package defpackage;

import android.animation.ValueAnimator;
public final class jlf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final klf b;

    public jlf(klf klfVar, byte b) {
        this.a = b;
        this.b = klfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        klf klfVar = this.b;
        switch (b) {
            case 0:
                klfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                klfVar.k.invalidate();
                if (klfVar.n > 1.0f && klfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(nm.M(12.0f), 0);
                    klfVar.r = ofInt;
                    ofInt.addUpdateListener(new jlf(klfVar, (byte) 2));
                    klfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    klfVar.r.start();
                    return;
                }
                return;
            case 1:
                klfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                klfVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (klfVar.i <= klfVar.o / 2) {
                    intValue = -intValue;
                }
                klfVar.p = intValue;
                klfVar.k.invalidate();
                return;
        }
    }
}
