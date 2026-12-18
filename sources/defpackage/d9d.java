package defpackage;

import android.animation.ValueAnimator;
public final class d9d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f9d b;

    public d9d(f9d f9dVar, byte b) {
        this.a = b;
        this.b = f9dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f9d f9dVar = this.b;
        switch (b) {
            case 0:
                f9dVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9dVar.k.invalidate();
                if (f9dVar.n > 1.0f && f9dVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(cm.M(12.0f), 0);
                    f9dVar.r = ofInt;
                    ofInt.addUpdateListener(new d9d(f9dVar, (byte) 2));
                    f9dVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    f9dVar.r.start();
                    return;
                }
                return;
            case 1:
                f9dVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                f9dVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (f9dVar.i <= f9dVar.o / 2) {
                    intValue = -intValue;
                }
                f9dVar.p = intValue;
                f9dVar.k.invalidate();
                return;
        }
    }
}
