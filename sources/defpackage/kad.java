package defpackage;

import android.animation.ValueAnimator;
public final class kad implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nad b;

    public kad(nad nadVar, byte b) {
        this.a = b;
        this.b = nadVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nad nadVar = this.b;
        switch (b) {
            case 0:
                nadVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nadVar.invalidate();
                return;
            case 1:
                nadVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nadVar.invalidate();
                return;
            case 2:
                nadVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nadVar.invalidate();
                return;
            default:
                nadVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nadVar.invalidate();
                return;
        }
    }
}
