package defpackage;

import android.animation.ValueAnimator;
public final class sjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tjb b;

    public sjb(tjb tjbVar, byte b) {
        this.a = b;
        this.b = tjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tjb tjbVar = this.b;
        switch (b) {
            case 0:
                tjbVar.b(valueAnimator);
                return;
            default:
                tjbVar.getClass();
                tjbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
