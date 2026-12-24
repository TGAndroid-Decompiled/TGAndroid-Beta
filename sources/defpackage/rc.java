package defpackage;

import android.animation.ValueAnimator;
public final class rc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wc b;

    public rc(wc wcVar, byte b) {
        this.a = b;
        this.b = wcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wc wcVar = this.b;
        switch (b) {
            case 0:
                wcVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wcVar.invalidate();
                return;
            case 1:
                wcVar.f(valueAnimator);
                return;
            case 2:
                wcVar.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            default:
                wcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
