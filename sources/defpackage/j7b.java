package defpackage;

import android.animation.ValueAnimator;
public final class j7b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m7b b;

    public j7b(m7b m7bVar, byte b) {
        this.a = b;
        this.b = m7bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m7b m7bVar = this.b;
        switch (b) {
            case 0:
                m7bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m7bVar.invalidate();
                return;
            case 1:
                m7bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                m7bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m7bVar.invalidate();
                return;
        }
    }
}
