package defpackage;

import android.animation.ValueAnimator;
public final class eib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bjb b;

    public eib(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.d1.m();
                return;
            default:
                bjbVar.n0();
                return;
        }
    }
}
