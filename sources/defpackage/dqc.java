package defpackage;

import android.animation.ValueAnimator;
public final class dqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gqc b;

    public dqc(gqc gqcVar, byte b) {
        this.a = b;
        this.b = gqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gqc gqcVar = this.b;
        switch (b) {
            case 0:
                gqcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gqcVar.invalidate();
                return;
            case 1:
                gqcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gqcVar.invalidate();
                return;
            case 2:
                gqcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gqcVar.invalidate();
                return;
            default:
                gqcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gqcVar.invalidate();
                return;
        }
    }
}
