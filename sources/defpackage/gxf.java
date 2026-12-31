package defpackage;

import android.animation.ValueAnimator;
public final class gxf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hxf b;

    public gxf(hxf hxfVar, byte b) {
        this.a = b;
        this.b = hxfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hxf hxfVar = this.b;
        switch (b) {
            case 0:
                hxfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hxfVar.k.invalidate();
                if (hxfVar.n > 1.0f && hxfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pm.M(12.0f), 0);
                    hxfVar.r = ofInt;
                    ofInt.addUpdateListener(new gxf(hxfVar, (byte) 2));
                    hxfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    hxfVar.r.start();
                    return;
                }
                return;
            case 1:
                hxfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hxfVar.k.invalidate();
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (hxfVar.i <= hxfVar.o / 2) {
                    intValue = -intValue;
                }
                hxfVar.p = intValue;
                hxfVar.k.invalidate();
                return;
        }
    }
}
