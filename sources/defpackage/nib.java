package defpackage;

import android.animation.ValueAnimator;
public final class nib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kjb b;

    public nib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.d1.m();
                return;
            default:
                kjbVar.n0();
                return;
        }
    }
}
