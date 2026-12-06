package defpackage;

import android.animation.ValueAnimator;
public final class rdc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final vdc c;

    public rdc(vdc vdcVar, int i) {
        this.c = vdcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        vdc vdcVar = this.c;
        vdcVar.O = true;
        vdcVar.n.scrollBy(0, floatValue - this.a);
        vdcVar.O = false;
        this.a = floatValue;
    }
}
