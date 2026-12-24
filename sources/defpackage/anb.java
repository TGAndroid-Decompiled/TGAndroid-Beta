package defpackage;

import android.animation.ValueAnimator;
public final class anb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xnb b;

    public anb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.d1.m();
                return;
            default:
                xnbVar.n0();
                return;
        }
    }
}
