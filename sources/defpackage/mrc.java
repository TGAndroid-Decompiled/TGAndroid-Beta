package defpackage;

import android.animation.ValueAnimator;
public final class mrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nrc b;

    public mrc(nrc nrcVar, byte b) {
        this.a = b;
        this.b = nrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nrc nrcVar = this.b;
        switch (b) {
            case 0:
                nrcVar.getClass();
                nrcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nrcVar.a(nrcVar.S, nrcVar.T);
                return;
            default:
                nrcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nrcVar.invalidate();
                return;
        }
    }
}
