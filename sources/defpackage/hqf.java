package defpackage;

import android.animation.ValueAnimator;
public final class hqf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wrf b;

    public hqf(wrf wrfVar, byte b) {
        this.a = b;
        this.b = wrfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wrf wrfVar = this.b;
        switch (b) {
            case 0:
                wrfVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                wrfVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wrfVar.m1();
                return;
        }
    }
}
