package defpackage;

import android.animation.ValueAnimator;
public final class ajb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xjb b;

    public ajb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                xjbVar.g1.m();
                return;
            default:
                xjbVar.n0();
                return;
        }
    }
}
