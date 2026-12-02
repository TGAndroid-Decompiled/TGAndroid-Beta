package defpackage;

import android.animation.ValueAnimator;
public final class dtc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gtc b;

    public dtc(gtc gtcVar, byte b) {
        this.a = b;
        this.b = gtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gtc gtcVar = this.b;
        switch (b) {
            case 0:
                gtcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gtcVar.invalidate();
                return;
            case 1:
                gtcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gtcVar.invalidate();
                return;
            case 2:
                gtcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gtcVar.invalidate();
                return;
            default:
                gtcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gtcVar.invalidate();
                return;
        }
    }
}
