package defpackage;

import android.animation.ValueAnimator;
public final class u4f implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final y4f c;

    public u4f(y4f y4fVar, int i) {
        this.c = y4fVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        y4f y4fVar = this.c;
        y4fVar.R = true;
        y4fVar.n.scrollBy(0, floatValue - this.a);
        y4fVar.R = false;
        this.a = floatValue;
    }
}
