package defpackage;

import android.animation.ValueAnimator;
public final class isc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lsc b;

    public isc(lsc lscVar, byte b) {
        this.a = b;
        this.b = lscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lsc lscVar = this.b;
        switch (b) {
            case 0:
                lscVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lscVar.invalidate();
                return;
            case 1:
                lscVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lscVar.invalidate();
                return;
            case 2:
                lscVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lscVar.invalidate();
                return;
            default:
                lscVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lscVar.invalidate();
                return;
        }
    }
}
