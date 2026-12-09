package defpackage;

import android.animation.ValueAnimator;
public final class lec implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final pec c;

    public lec(pec pecVar, int i) {
        this.c = pecVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        pec pecVar = this.c;
        pecVar.O = true;
        pecVar.n.scrollBy(0, floatValue - this.a);
        pecVar.O = false;
        this.a = floatValue;
    }
}
