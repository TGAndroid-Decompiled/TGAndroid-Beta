package defpackage;

import android.animation.ValueAnimator;
public final class fad implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final had b;

    public fad(had hadVar, byte b) {
        this.a = b;
        this.b = hadVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        had hadVar = this.b;
        switch (b) {
            case 0:
                hadVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hadVar.k.invalidate();
                if (hadVar.n > 1.0f && hadVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(cn.M(12.0f), 0);
                    hadVar.r = ofInt;
                    ofInt.addUpdateListener(new fad(hadVar, (byte) 2));
                    hadVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    hadVar.r.start();
                    return;
                }
                return;
            case 1:
                hadVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hadVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (hadVar.i <= hadVar.o / 2) {
                    intValue = -intValue;
                }
                hadVar.p = intValue;
                hadVar.k.invalidate();
                return;
        }
    }
}
