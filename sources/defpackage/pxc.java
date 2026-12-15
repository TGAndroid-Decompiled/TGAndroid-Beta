package defpackage;

import android.animation.ValueAnimator;
public final class pxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sxc b;

    public pxc(sxc sxcVar, byte b) {
        this.a = b;
        this.b = sxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sxc sxcVar = this.b;
        switch (b) {
            case 0:
                sxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sxcVar.invalidate();
                return;
            case 1:
                sxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sxcVar.invalidate();
                return;
            case 2:
                sxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sxcVar.invalidate();
                return;
            default:
                sxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                sxcVar.invalidate();
                return;
        }
    }
}
