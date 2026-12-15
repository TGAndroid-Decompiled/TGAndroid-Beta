package defpackage;

import android.animation.ValueAnimator;
public final class ujb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vjb b;

    public ujb(vjb vjbVar, byte b) {
        this.a = b;
        this.b = vjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vjb vjbVar = this.b;
        switch (b) {
            case 0:
                vjbVar.b(valueAnimator);
                return;
            default:
                vjbVar.getClass();
                vjbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
