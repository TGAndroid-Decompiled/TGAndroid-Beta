package defpackage;

import android.animation.ValueAnimator;
public final class rgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ohb b;

    public rgb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.d1.m();
                return;
            default:
                ohbVar.n0();
                return;
        }
    }
}
