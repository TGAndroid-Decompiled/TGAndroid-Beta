package defpackage;

import android.animation.ValueAnimator;
public final class jxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lxc b;

    public jxc(lxc lxcVar, byte b) {
        this.a = b;
        this.b = lxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lxc lxcVar = this.b;
        switch (b) {
            case 0:
                lxcVar.getClass();
                lxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                lxcVar.U.c();
                return;
            case 1:
                lxcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lxcVar.invalidate();
                lxcVar.U.c();
                return;
            case 2:
                lxcVar.getClass();
                lxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                lxcVar.U.c();
                return;
            case 3:
                lxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                return;
            case 4:
                lxcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                return;
            default:
                lxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lxcVar.invalidate();
                return;
        }
    }
}
