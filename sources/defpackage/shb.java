package defpackage;

import android.animation.ValueAnimator;
public final class shb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vhb b;

    public shb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vhb vhbVar = this.b;
        switch (b) {
            case 0:
                hib hibVar = vhbVar.C0;
                hibVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar.V();
                return;
            default:
                hib hibVar2 = vhbVar.C0;
                hibVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hibVar2.V();
                return;
        }
    }
}
