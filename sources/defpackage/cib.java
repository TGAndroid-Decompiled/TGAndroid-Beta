package defpackage;

import android.animation.ValueAnimator;
public final class cib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dib b;

    public cib(dib dibVar, byte b) {
        this.a = b;
        this.b = dibVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dib dibVar = this.b;
        switch (b) {
            case 0:
                dibVar.b(valueAnimator);
                return;
            default:
                dibVar.getClass();
                dibVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
