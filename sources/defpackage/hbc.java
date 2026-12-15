package defpackage;

import android.animation.ValueAnimator;
public final class hbc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jbc b;

    public hbc(jbc jbcVar, byte b) {
        this.a = b;
        this.b = jbcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jbc jbcVar = this.b;
        switch (b) {
            case 0:
                jbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jbcVar.h();
                jbcVar.g();
                return;
            default:
                jbcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jbcVar.h.invalidate();
                return;
        }
    }
}
