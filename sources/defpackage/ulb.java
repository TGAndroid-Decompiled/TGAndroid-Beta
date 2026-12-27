package defpackage;

import android.animation.ValueAnimator;
public final class ulb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xlb b;

    public ulb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlbVar.invalidate();
                return;
            case 1:
                xlbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                xlbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xlbVar.invalidate();
                return;
        }
    }
}
