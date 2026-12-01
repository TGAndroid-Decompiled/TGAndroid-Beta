package defpackage;

import android.animation.ValueAnimator;
public final class dsc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gsc b;

    public dsc(gsc gscVar, byte b) {
        this.a = b;
        this.b = gscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gsc gscVar = this.b;
        switch (b) {
            case 0:
                gscVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gscVar.invalidate();
                return;
            case 1:
                gscVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gscVar.invalidate();
                return;
            case 2:
                gscVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gscVar.invalidate();
                return;
            default:
                gscVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gscVar.invalidate();
                return;
        }
    }
}
