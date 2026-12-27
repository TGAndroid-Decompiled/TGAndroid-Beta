package defpackage;

import android.animation.ValueAnimator;
public final class jae implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final nae c;

    public jae(nae naeVar, int i) {
        this.c = naeVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        nae naeVar = this.c;
        naeVar.R = true;
        naeVar.n.scrollBy(0, floatValue - this.a);
        naeVar.R = false;
        this.a = floatValue;
    }
}
