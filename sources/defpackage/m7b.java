package defpackage;

import android.animation.ValueAnimator;
public final class m7b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p7b b;

    public m7b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7bVar.invalidate();
                return;
            case 1:
                p7bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                p7bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p7bVar.invalidate();
                return;
        }
    }
}
