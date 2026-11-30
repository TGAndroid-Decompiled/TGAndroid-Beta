package defpackage;

import android.animation.ValueAnimator;
public final class teb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qfb b;

    public teb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.d1.m();
                return;
            default:
                qfbVar.n0();
                return;
        }
    }
}
