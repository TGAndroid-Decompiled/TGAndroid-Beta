package defpackage;

import android.animation.ValueAnimator;
public final class b5b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e5b b;

    public b5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5bVar.invalidate();
                return;
            case 1:
                e5bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                e5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5bVar.invalidate();
                return;
        }
    }
}
