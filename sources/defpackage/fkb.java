package defpackage;

import android.animation.ValueAnimator;
public final class fkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ikb b;

    public fkb(ikb ikbVar, byte b) {
        this.a = b;
        this.b = ikbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ikb ikbVar = this.b;
        switch (b) {
            case 0:
                ukb ukbVar = ikbVar.i0;
                ukbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar.V();
                return;
            default:
                ukb ukbVar2 = ikbVar.i0;
                ukbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar2.V();
                return;
        }
    }
}
