package defpackage;

import android.animation.ValueAnimator;
public final class fjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ijb b;

    public fjb(ijb ijbVar, byte b) {
        this.a = b;
        this.b = ijbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ijb ijbVar = this.b;
        switch (b) {
            case 0:
                ujb ujbVar = ijbVar.C0;
                ujbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.V();
                return;
            default:
                ujb ujbVar2 = ijbVar.C0;
                ujbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar2.V();
                return;
        }
    }
}
