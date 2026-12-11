package defpackage;

import android.animation.ValueAnimator;
public final class gec implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final kec c;

    public gec(kec kecVar, int i) {
        this.c = kecVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        kec kecVar = this.c;
        kecVar.O = true;
        kecVar.n.scrollBy(0, floatValue - this.a);
        kecVar.O = false;
        this.a = floatValue;
    }
}
