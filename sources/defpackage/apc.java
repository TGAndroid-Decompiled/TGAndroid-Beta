package defpackage;

import android.animation.ValueAnimator;
public final class apc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final epc c;

    public apc(epc epcVar, int i) {
        this.c = epcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        epc epcVar = this.c;
        epcVar.R = true;
        epcVar.n.scrollBy(0, floatValue - this.a);
        epcVar.R = false;
        this.a = floatValue;
    }
}
