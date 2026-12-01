package defpackage;

import android.animation.ValueAnimator;
public final class ama implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zma b;
    public final eoa c;

    public ama(eoa eoaVar, zma zmaVar, byte b) {
        this.a = b;
        this.c = eoaVar;
        this.b = zmaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zma zmaVar = this.b;
        eoa eoaVar = this.c;
        switch (b) {
            case 0:
                eoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                return;
            default:
                eoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                return;
        }
    }
}
