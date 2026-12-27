package defpackage;

import android.animation.ValueAnimator;
public final class htb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final itb b;

    public htb(itb itbVar, byte b) {
        this.a = b;
        this.b = itbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        itb itbVar = this.b;
        switch (b) {
            case 0:
                itbVar.b(valueAnimator);
                return;
            default:
                itbVar.getClass();
                itbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
