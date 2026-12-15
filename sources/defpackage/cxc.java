package defpackage;

import android.animation.ValueAnimator;
public final class cxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fxc b;

    public cxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxcVar.invalidate();
                return;
            case 1:
                fxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxcVar.invalidate();
                return;
            case 2:
                fxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxcVar.invalidate();
                return;
            default:
                fxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fxcVar.invalidate();
                return;
        }
    }
}
