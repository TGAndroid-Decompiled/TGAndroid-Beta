package defpackage;

import android.animation.ValueAnimator;
public final class p8c implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final t8c c;

    public p8c(t8c t8cVar, int i) {
        this.c = t8cVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        t8c t8cVar = this.c;
        t8cVar.O = true;
        t8cVar.n.scrollBy(0, floatValue - this.a);
        t8cVar.O = false;
        this.a = floatValue;
    }
}
