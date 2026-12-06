package defpackage;

import android.animation.ValueAnimator;
public final class ghb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hhb b;

    public ghb(hhb hhbVar, byte b) {
        this.a = b;
        this.b = hhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hhb hhbVar = this.b;
        switch (b) {
            case 0:
                hhbVar.b(valueAnimator);
                return;
            default:
                hhbVar.getClass();
                hhbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
