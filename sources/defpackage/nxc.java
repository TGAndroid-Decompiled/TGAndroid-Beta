package defpackage;

import android.animation.ValueAnimator;
public final class nxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qxc b;

    public nxc(qxc qxcVar, byte b) {
        this.a = b;
        this.b = qxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qxc qxcVar = this.b;
        switch (b) {
            case 0:
                qxcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxcVar.invalidate();
                return;
            case 1:
                qxcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qxcVar.invalidate();
                return;
            case 2:
                qxcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qxcVar.invalidate();
                return;
            default:
                qxcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qxcVar.invalidate();
                return;
        }
    }
}
