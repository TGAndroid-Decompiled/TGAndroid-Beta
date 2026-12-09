package defpackage;

import android.animation.ValueAnimator;
public final class kkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nkb b;

    public kkb(nkb nkbVar, byte b) {
        this.a = b;
        this.b = nkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nkb nkbVar = this.b;
        switch (b) {
            case 0:
                zkb zkbVar = nkbVar.i0;
                zkbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.V();
                return;
            default:
                zkb zkbVar2 = nkbVar.i0;
                zkbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar2.V();
                return;
        }
    }
}
