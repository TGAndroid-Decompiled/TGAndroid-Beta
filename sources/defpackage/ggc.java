package defpackage;

import android.animation.ValueAnimator;
public final class ggc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final kgc c;

    public ggc(kgc kgcVar, int i) {
        this.c = kgcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        kgc kgcVar = this.c;
        kgcVar.O = true;
        kgcVar.n.scrollBy(0, floatValue - this.a);
        kgcVar.O = false;
        this.a = floatValue;
    }
}
