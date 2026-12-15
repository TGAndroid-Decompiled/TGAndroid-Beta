package defpackage;

import android.animation.ValueAnimator;
public final class alb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xlb b;

    public alb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.d1.m();
                return;
            default:
                xlbVar.n0();
                return;
        }
    }
}
