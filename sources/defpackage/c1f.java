package defpackage;

import android.animation.ValueAnimator;
public final class c1f implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final g1f c;

    public c1f(g1f g1fVar, int i) {
        this.c = g1fVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        g1f g1fVar = this.c;
        g1fVar.R = true;
        g1fVar.n.scrollBy(0, floatValue - this.a);
        g1fVar.R = false;
        this.a = floatValue;
    }
}
