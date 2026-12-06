package defpackage;

import android.animation.ValueAnimator;
public final class ojb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rjb b;

    public ojb(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rjb rjbVar = this.b;
        switch (b) {
            case 0:
                dkb dkbVar = rjbVar.i0;
                dkbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.V();
                return;
            default:
                dkb dkbVar2 = rjbVar.i0;
                dkbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar2.V();
                return;
        }
    }
}
