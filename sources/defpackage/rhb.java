package defpackage;

import android.animation.ValueAnimator;
public final class rhb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uhb b;

    public rhb(uhb uhbVar, byte b) {
        this.a = b;
        this.b = uhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                gib gibVar = uhbVar.C0;
                gibVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar.V();
                return;
            default:
                gib gibVar2 = uhbVar.C0;
                gibVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar2.V();
                return;
        }
    }
}
