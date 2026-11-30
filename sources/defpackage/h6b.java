package defpackage;

import android.animation.ValueAnimator;
public final class h6b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k6b b;

    public h6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.invalidate();
                return;
            case 1:
                k6bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                k6bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6bVar.invalidate();
                return;
        }
    }
}
