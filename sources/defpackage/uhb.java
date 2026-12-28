package defpackage;

import android.animation.ValueAnimator;
public final class uhb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vhb b;

    public uhb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                vhbVar.b(valueAnimator);
                return;
            default:
                vhbVar.getClass();
                vhbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
