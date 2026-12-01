package defpackage;

import android.animation.ValueAnimator;
public final class ebc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final ibc c;

    public ebc(ibc ibcVar, int i) {
        this.c = ibcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        ibc ibcVar = this.c;
        ibcVar.O = true;
        ibcVar.n.scrollBy(0, floatValue - this.a);
        ibcVar.O = false;
        this.a = floatValue;
    }
}
