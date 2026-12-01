package defpackage;

import android.animation.ValueAnimator;
public final class peb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final reb b;

    public peb(reb rebVar, byte b) {
        this.a = b;
        this.b = rebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        reb rebVar = this.b;
        switch (b) {
            case 0:
                rebVar.b(valueAnimator);
                return;
            default:
                rebVar.getClass();
                rebVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
