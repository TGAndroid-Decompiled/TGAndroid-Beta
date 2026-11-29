package defpackage;

import android.animation.ValueAnimator;
public final class i5b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l5b b;

    public i5b(l5b l5bVar, byte b) {
        this.a = b;
        this.b = l5bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l5b l5bVar = this.b;
        switch (b) {
            case 0:
                l5bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5bVar.invalidate();
                return;
            case 1:
                l5bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                l5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5bVar.invalidate();
                return;
        }
    }
}
