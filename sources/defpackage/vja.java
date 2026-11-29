package defpackage;

import android.animation.ValueAnimator;
public final class vja implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uka b;
    public final zla c;

    public vja(zla zlaVar, uka ukaVar, byte b) {
        this.a = b;
        this.c = zlaVar;
        this.b = ukaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uka ukaVar = this.b;
        zla zlaVar = this.c;
        switch (b) {
            case 0:
                zlaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukaVar.h.invalidate();
                return;
            default:
                zlaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukaVar.h.invalidate();
                return;
        }
    }
}
