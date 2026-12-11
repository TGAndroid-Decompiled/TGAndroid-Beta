package defpackage;

import android.animation.ValueAnimator;
public final class cvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final evc b;

    public cvc(evc evcVar, byte b) {
        this.a = b;
        this.b = evcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        evc evcVar = this.b;
        switch (b) {
            case 0:
                evcVar.getClass();
                evcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                evcVar.U.c();
                return;
            case 1:
                evcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                evcVar.invalidate();
                evcVar.U.c();
                return;
            case 2:
                evcVar.getClass();
                evcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                evcVar.U.c();
                return;
            case 3:
                evcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                return;
            case 4:
                evcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                return;
            default:
                evcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                return;
        }
    }
}
