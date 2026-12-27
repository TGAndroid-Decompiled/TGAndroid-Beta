package defpackage;

import android.animation.ValueAnimator;
public final class pvb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final svb b;

    public pvb(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                ewb ewbVar = svbVar.m0;
                ewbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.V();
                return;
            default:
                ewb ewbVar2 = svbVar.m0;
                ewbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar2.V();
                return;
        }
    }
}
