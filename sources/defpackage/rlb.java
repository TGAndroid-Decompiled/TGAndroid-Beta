package defpackage;

import android.animation.ValueAnimator;
public final class rlb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ulb b;

    public rlb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                gmb gmbVar = ulbVar.j0;
                gmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.V();
                return;
            default:
                gmb gmbVar2 = ulbVar.j0;
                gmbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar2.V();
                return;
        }
    }
}
