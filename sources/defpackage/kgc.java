package defpackage;

import android.animation.ValueAnimator;
public final class kgc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final ogc c;

    public kgc(ogc ogcVar, int i) {
        this.c = ogcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        ogc ogcVar = this.c;
        ogcVar.O = true;
        ogcVar.n.scrollBy(0, floatValue - this.a);
        ogcVar.O = false;
        this.a = floatValue;
    }
}
