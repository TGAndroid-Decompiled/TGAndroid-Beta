package defpackage;

import android.animation.ValueAnimator;
public final class qeb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final seb b;

    public qeb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.b(valueAnimator);
                return;
            default:
                sebVar.getClass();
                sebVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
