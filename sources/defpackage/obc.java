package defpackage;

import android.animation.ValueAnimator;
public final class obc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qbc b;

    public obc(qbc qbcVar, byte b) {
        this.a = b;
        this.b = qbcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qbc qbcVar = this.b;
        switch (b) {
            case 0:
                qbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qbcVar.h();
                qbcVar.g();
                return;
            default:
                qbcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                qbcVar.h.invalidate();
                return;
        }
    }
}
