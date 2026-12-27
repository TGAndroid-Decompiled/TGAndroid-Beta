package defpackage;

import android.animation.ValueAnimator;
public final class qte implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tte b;

    public qte(tte tteVar, byte b) {
        this.a = b;
        this.b = tteVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                tteVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tteVar.invalidate();
                return;
            case 1:
                tteVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tteVar.invalidate();
                return;
            case 2:
                tteVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tteVar.invalidate();
                return;
            default:
                tteVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tteVar.invalidate();
                return;
        }
    }
}
