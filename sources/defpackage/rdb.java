package defpackage;

import android.animation.ValueAnimator;
public final class rdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final neb b;

    public rdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.g1.m();
                return;
            default:
                nebVar.n0();
                return;
        }
    }
}
