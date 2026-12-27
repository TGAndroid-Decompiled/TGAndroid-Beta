package defpackage;

import android.animation.ValueAnimator;
public final class ny implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qy b;

    public ny(qy qyVar, byte b) {
        this.a = b;
        this.b = qyVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qy qyVar = this.b;
        switch (b) {
            case 0:
                qyVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qyVar.c.invalidate();
                qyVar.u();
                qyVar.r();
                return;
            case 1:
                qyVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qyVar.A();
                qyVar.u();
                qyVar.r();
                return;
            default:
                qyVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!qyVar.n) {
                    qyVar.A();
                }
                qyVar.u();
                qyVar.r();
                return;
        }
    }
}
