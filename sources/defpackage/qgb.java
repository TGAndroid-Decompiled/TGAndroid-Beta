package defpackage;

import android.animation.ValueAnimator;
public final class qgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nhb b;

    public qgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.d1.m();
                return;
            default:
                nhbVar.n0();
                return;
        }
    }
}
