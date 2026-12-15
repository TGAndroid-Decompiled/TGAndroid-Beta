package defpackage;

import android.animation.ValueAnimator;
public final class hxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jxc b;

    public hxc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.getClass();
                jxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                jxcVar.U.c();
                return;
            case 1:
                jxcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jxcVar.invalidate();
                jxcVar.U.c();
                return;
            case 2:
                jxcVar.getClass();
                jxcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                jxcVar.U.c();
                return;
            case 3:
                jxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                return;
            case 4:
                jxcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                return;
            default:
                jxcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jxcVar.invalidate();
                return;
        }
    }
}
