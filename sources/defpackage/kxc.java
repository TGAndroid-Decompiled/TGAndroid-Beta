package defpackage;

import android.animation.ValueAnimator;
public final class kxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nxc b;

    public kxc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                nxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nxcVar.invalidate();
                return;
            case 1:
                nxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nxcVar.invalidate();
                return;
            case 2:
                nxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nxcVar.invalidate();
                return;
            default:
                nxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                nxcVar.invalidate();
                return;
        }
    }
}
