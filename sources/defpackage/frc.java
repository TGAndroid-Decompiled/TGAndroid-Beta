package defpackage;

import android.animation.ValueAnimator;
public final class frc implements ValueAnimator.AnimatorUpdateListener {
    public int a = 0;
    public final int b;
    public final jrc c;

    public frc(jrc jrcVar, int i) {
        this.c = jrcVar;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * this.b);
        jrc jrcVar = this.c;
        jrcVar.R = true;
        jrcVar.n.scrollBy(0, floatValue - this.a);
        jrcVar.R = false;
        this.a = floatValue;
    }
}
