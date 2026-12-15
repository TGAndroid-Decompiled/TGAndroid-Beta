package defpackage;

import android.animation.ValueAnimator;
public final class exc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gxc b;

    public exc(gxc gxcVar, byte b) {
        this.a = b;
        this.b = gxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gxc gxcVar = this.b;
        switch (b) {
            case 0:
                gxcVar.getClass();
                gxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                gxcVar.U.c();
                return;
            case 1:
                gxcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxcVar.invalidate();
                gxcVar.U.c();
                return;
            case 2:
                gxcVar.getClass();
                gxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                gxcVar.U.c();
                return;
            case 3:
                gxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                return;
            case 4:
                gxcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                return;
            default:
                gxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.invalidate();
                return;
        }
    }
}
