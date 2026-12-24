package defpackage;

import android.animation.ValueAnimator;
public final class pba implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sba b;

    public pba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                sbaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.U.i0.invalidate();
                return;
            case 1:
                sbaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.U.i0.invalidate();
                return;
            default:
                sbaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.U.i0.invalidate();
                return;
        }
    }
}
