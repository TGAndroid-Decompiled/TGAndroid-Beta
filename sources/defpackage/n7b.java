package defpackage;

import android.animation.ValueAnimator;
public final class n7b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q7b b;

    public n7b(q7b q7bVar, byte b) {
        this.a = b;
        this.b = q7bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q7b q7bVar = this.b;
        switch (b) {
            case 0:
                q7bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.invalidate();
                return;
            case 1:
                q7bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                q7bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.invalidate();
                return;
        }
    }
}
