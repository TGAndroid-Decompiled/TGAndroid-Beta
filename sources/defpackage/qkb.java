package defpackage;

import android.animation.ValueAnimator;
public final class qkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nlb b;

    public qkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.d1.m();
                return;
            default:
                nlbVar.n0();
                return;
        }
    }
}
