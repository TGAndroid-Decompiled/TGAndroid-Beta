package defpackage;

import android.animation.ValueAnimator;
public final class gcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jcb b;

    public gcb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                jcbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcbVar.invalidate();
                return;
            case 1:
                jcbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                jcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcbVar.invalidate();
                return;
        }
    }
}
