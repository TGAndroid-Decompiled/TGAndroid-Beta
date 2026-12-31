package defpackage;

import android.animation.ValueAnimator;
public final class kcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lcb b;

    public kcb(lcb lcbVar, byte b) {
        this.a = b;
        this.b = lcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lcb lcbVar = this.b;
        switch (b) {
            case 0:
                lcbVar.b(valueAnimator);
                return;
            default:
                lcbVar.getClass();
                lcbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
