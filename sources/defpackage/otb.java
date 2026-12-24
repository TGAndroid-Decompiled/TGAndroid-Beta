package defpackage;

import android.animation.ValueAnimator;
public final class otb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ptb b;

    public otb(ptb ptbVar, byte b) {
        this.a = b;
        this.b = ptbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ptb ptbVar = this.b;
        switch (b) {
            case 0:
                ptbVar.b(valueAnimator);
                return;
            default:
                ptbVar.getClass();
                ptbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
