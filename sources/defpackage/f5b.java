package defpackage;

import android.animation.ValueAnimator;
public final class f5b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i5b b;

    public f5b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i5b i5bVar = this.b;
        switch (b) {
            case 0:
                i5bVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5bVar.invalidate();
                return;
            case 1:
                i5bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                i5bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5bVar.invalidate();
                return;
        }
    }
}
