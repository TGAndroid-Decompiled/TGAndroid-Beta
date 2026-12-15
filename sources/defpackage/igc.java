package defpackage;

import android.animation.ValueAnimator;
public final class igc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final mgc c;

    public igc(mgc mgcVar, int i) {
        this.c = mgcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        mgc mgcVar = this.c;
        mgcVar.O = true;
        mgcVar.n.scrollBy(0, floatValue - this.a);
        mgcVar.O = false;
        this.a = floatValue;
    }
}
