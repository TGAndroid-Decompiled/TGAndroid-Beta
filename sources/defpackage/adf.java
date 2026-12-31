package defpackage;

import android.animation.ValueAnimator;
public final class adf implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final edf c;

    public adf(edf edfVar, int i) {
        this.c = edfVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        edf edfVar = this.c;
        edfVar.R = true;
        edfVar.n.scrollBy(0, floatValue - this.a);
        edfVar.R = false;
        this.a = floatValue;
    }
}
