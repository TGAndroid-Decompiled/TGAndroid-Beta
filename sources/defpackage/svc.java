package defpackage;

import android.animation.ValueAnimator;
public final class svc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vvc b;

    public svc(vvc vvcVar, byte b) {
        this.a = b;
        this.b = vvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vvc vvcVar = this.b;
        switch (b) {
            case 0:
                vvcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vvcVar.invalidate();
                return;
            case 1:
                vvcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vvcVar.invalidate();
                return;
            case 2:
                vvcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vvcVar.invalidate();
                return;
            default:
                vvcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vvcVar.invalidate();
                return;
        }
    }
}
