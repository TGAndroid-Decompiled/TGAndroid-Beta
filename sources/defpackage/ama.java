package defpackage;

import android.animation.ValueAnimator;
public final class ama implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zma b;
    public final foa c;

    public ama(foa foaVar, zma zmaVar, byte b) {
        this.a = b;
        this.c = foaVar;
        this.b = zmaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zma zmaVar = this.b;
        foa foaVar = this.c;
        switch (b) {
            case 0:
                foaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                return;
            default:
                foaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                return;
        }
    }
}
