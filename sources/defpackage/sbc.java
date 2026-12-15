package defpackage;

import android.animation.ValueAnimator;
public final class sbc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ubc b;

    public sbc(ubc ubcVar, byte b) {
        this.a = b;
        this.b = ubcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ubc ubcVar = this.b;
        switch (b) {
            case 0:
                ubcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ubcVar.h();
                ubcVar.g();
                return;
            default:
                ubcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ubcVar.h.invalidate();
                return;
        }
    }
}
