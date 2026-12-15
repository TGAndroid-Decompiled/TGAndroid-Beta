package defpackage;

import android.animation.ValueAnimator;
public final class qbc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sbc b;

    public qbc(sbc sbcVar, byte b) {
        this.a = b;
        this.b = sbcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sbc sbcVar = this.b;
        switch (b) {
            case 0:
                sbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbcVar.h();
                sbcVar.g();
                return;
            default:
                sbcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                sbcVar.h.invalidate();
                return;
        }
    }
}
