package defpackage;

import android.animation.ValueAnimator;
public final class neb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qeb b;

    public neb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                cfb cfbVar = qebVar.s0;
                cfbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.V();
                return;
            default:
                cfb cfbVar2 = qebVar.s0;
                cfbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar2.V();
                return;
        }
    }
}
