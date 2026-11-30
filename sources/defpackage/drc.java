package defpackage;

import android.animation.ValueAnimator;
public final class drc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final grc b;

    public drc(grc grcVar, byte b) {
        this.a = b;
        this.b = grcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        grc grcVar = this.b;
        switch (b) {
            case 0:
                grcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                grcVar.invalidate();
                return;
            case 1:
                grcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                grcVar.invalidate();
                return;
            case 2:
                grcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                grcVar.invalidate();
                return;
            default:
                grcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                grcVar.invalidate();
                return;
        }
    }
}
