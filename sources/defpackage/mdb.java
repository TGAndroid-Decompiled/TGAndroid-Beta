package defpackage;

import android.animation.ValueAnimator;
public final class mdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jeb b;

    public mdb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.d1.m();
                return;
            default:
                jebVar.n0();
                return;
        }
    }
}
