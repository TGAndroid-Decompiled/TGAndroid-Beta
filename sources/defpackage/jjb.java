package defpackage;

import android.animation.ValueAnimator;
public final class jjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gkb b;

    public jjb(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.d1.m();
                return;
            default:
                gkbVar.n0();
                return;
        }
    }
}
