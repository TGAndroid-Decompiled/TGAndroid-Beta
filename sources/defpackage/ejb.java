package defpackage;

import android.animation.ValueAnimator;
public final class ejb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bkb b;

    public ejb(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.d1.m();
                return;
            default:
                bkbVar.n0();
                return;
        }
    }
}
