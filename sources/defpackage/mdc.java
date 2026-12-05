package defpackage;

import android.animation.ValueAnimator;
public final class mdc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final qdc c;

    public mdc(qdc qdcVar, int i) {
        this.c = qdcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        qdc qdcVar = this.c;
        qdcVar.O = true;
        qdcVar.n.scrollBy(0, floatValue - this.a);
        qdcVar.O = false;
        this.a = floatValue;
    }
}
