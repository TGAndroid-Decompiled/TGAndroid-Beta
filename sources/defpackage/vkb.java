package defpackage;

import android.animation.ValueAnimator;
public final class vkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rlb b;

    public vkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.g1.m();
                return;
            default:
                rlbVar.n0();
                return;
        }
    }
}
