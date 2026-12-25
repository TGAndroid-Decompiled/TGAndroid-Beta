package defpackage;

import android.animation.ValueAnimator;
public final class psb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qsb b;

    public psb(qsb qsbVar, byte b) {
        this.a = b;
        this.b = qsbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qsb qsbVar = this.b;
        switch (b) {
            case 0:
                qsbVar.b(valueAnimator);
                return;
            default:
                qsbVar.getClass();
                qsbVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
