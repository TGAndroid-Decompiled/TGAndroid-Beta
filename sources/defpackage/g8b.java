package defpackage;

import android.animation.ValueAnimator;
public final class g8b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j8b b;

    public g8b(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                j8bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j8bVar.invalidate();
                return;
            case 1:
                j8bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                j8bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j8bVar.invalidate();
                return;
        }
    }
}
