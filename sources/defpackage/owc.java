package defpackage;

import android.animation.ValueAnimator;
public final class owc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qwc b;

    public owc(qwc qwcVar, byte b) {
        this.a = b;
        this.b = qwcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qwc qwcVar = this.b;
        switch (b) {
            case 0:
                qwcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qwcVar.k.invalidate();
                if (qwcVar.n > 1.0f && qwcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(am.M(12.0f), 0);
                    qwcVar.r = ofInt;
                    ofInt.addUpdateListener(new owc(qwcVar, (byte) 2));
                    qwcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    qwcVar.r.start();
                    return;
                }
                return;
            case 1:
                qwcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qwcVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (qwcVar.i <= qwcVar.o / 2) {
                    intValue = -intValue;
                }
                qwcVar.p = intValue;
                qwcVar.k.invalidate();
                return;
        }
    }
}
