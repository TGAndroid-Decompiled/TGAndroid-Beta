package defpackage;

import android.animation.ValueAnimator;
public final class ijb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jjb b;

    public ijb(jjb jjbVar, byte b) {
        this.a = b;
        this.b = jjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jjb jjbVar = this.b;
        switch (b) {
            case 0:
                jjbVar.b(valueAnimator);
                return;
            default:
                jjbVar.getClass();
                jjbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
