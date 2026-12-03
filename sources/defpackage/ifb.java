package defpackage;

import android.animation.ValueAnimator;
public final class ifb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kfb b;

    public ifb(kfb kfbVar, byte b) {
        this.a = b;
        this.b = kfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kfb kfbVar = this.b;
        switch (b) {
            case 0:
                kfbVar.b(valueAnimator);
                return;
            default:
                kfbVar.getClass();
                kfbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
