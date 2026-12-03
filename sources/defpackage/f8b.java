package defpackage;

import android.animation.ValueAnimator;
public final class f8b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i8b b;

    public f8b(i8b i8bVar, byte b) {
        this.a = b;
        this.b = i8bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i8b i8bVar = this.b;
        switch (b) {
            case 0:
                i8bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8bVar.invalidate();
                return;
            case 1:
                i8bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                i8bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8bVar.invalidate();
                return;
        }
    }
}
