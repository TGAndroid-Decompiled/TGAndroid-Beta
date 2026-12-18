package defpackage;

import android.animation.ValueAnimator;
public final class mrb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nrb b;

    public mrb(nrb nrbVar, byte b) {
        this.a = b;
        this.b = nrbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nrb nrbVar = this.b;
        switch (b) {
            case 0:
                nrbVar.b(valueAnimator);
                return;
            default:
                nrbVar.getClass();
                nrbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
