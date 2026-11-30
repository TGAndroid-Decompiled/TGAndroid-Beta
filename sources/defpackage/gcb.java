package defpackage;

import android.animation.ValueAnimator;
public final class gcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hcb b;

    public gcb(hcb hcbVar, byte b) {
        this.a = b;
        this.b = hcbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                hcbVar.b(valueAnimator);
                return;
            default:
                hcbVar.getClass();
                hcbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
