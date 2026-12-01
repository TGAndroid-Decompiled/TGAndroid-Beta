package defpackage;

import android.animation.ValueAnimator;
public final class bbc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final fbc c;

    public bbc(fbc fbcVar, int i) {
        this.c = fbcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        fbc fbcVar = this.c;
        fbcVar.O = true;
        fbcVar.n.scrollBy(0, floatValue - this.a);
        fbcVar.O = false;
        this.a = floatValue;
    }
}
