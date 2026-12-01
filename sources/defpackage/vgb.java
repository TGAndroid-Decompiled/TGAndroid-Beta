package defpackage;

import android.animation.ValueAnimator;
public final class vgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ygb b;

    public vgb(ygb ygbVar, byte b) {
        this.a = b;
        this.b = ygbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                khb khbVar = ygbVar.y0;
                khbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar.V();
                return;
            default:
                khb khbVar2 = ygbVar.y0;
                khbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar2.V();
                return;
        }
    }
}
