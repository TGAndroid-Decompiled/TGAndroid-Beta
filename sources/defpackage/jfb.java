package defpackage;

import android.animation.ValueAnimator;
public final class jfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lfb b;

    public jfb(lfb lfbVar, byte b) {
        this.a = b;
        this.b = lfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                lfbVar.b(valueAnimator);
                return;
            default:
                lfbVar.getClass();
                lfbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
