package defpackage;

import android.animation.ValueAnimator;
public final class vdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final seb b;

    public vdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.d1.m();
                return;
            default:
                sebVar.n0();
                return;
        }
    }
}
