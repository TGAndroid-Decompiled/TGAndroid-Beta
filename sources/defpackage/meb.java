package defpackage;

import android.animation.ValueAnimator;
public final class meb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oeb b;

    public meb(oeb oebVar, byte b) {
        this.a = b;
        this.b = oebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oeb oebVar = this.b;
        switch (b) {
            case 0:
                oebVar.b(valueAnimator);
                return;
            default:
                oebVar.getClass();
                oebVar.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
