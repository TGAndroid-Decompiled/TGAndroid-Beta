package defpackage;

import android.animation.ValueAnimator;
public final class pjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qjb b;

    public pjb(qjb qjbVar, byte b) {
        this.a = b;
        this.b = qjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qjb qjbVar = this.b;
        switch (b) {
            case 0:
                qjbVar.b(valueAnimator);
                return;
            default:
                qjbVar.getClass();
                qjbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
