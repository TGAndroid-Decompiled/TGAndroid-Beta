package defpackage;

import android.animation.ValueAnimator;
public final class jvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kvc b;

    public jvc(kvc kvcVar, byte b) {
        this.a = b;
        this.b = kvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kvc kvcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                kvcVar.d = intValue;
                kvcVar.e = intValue;
                kvcVar.f = intValue;
                kvcVar.h = intValue;
                kvcVar.n = intValue;
                kvcVar.invalidate();
                return;
            default:
                kvcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kvcVar.d = bm.X1(floatValue, kvcVar.G, bm.M(56.0f));
                kvcVar.e = bm.X1(floatValue, kvcVar.G, bm.M(36.0f));
                kvcVar.f = bm.X1(floatValue, kvcVar.G, bm.M(60.0f));
                kvcVar.h = bm.X1(floatValue, kvcVar.G, bm.M(36.0f));
                kvcVar.n = bm.X1(floatValue, kvcVar.G, bm.M(64.0f));
                kvcVar.r = bm.X1(floatValue, 0, bm.M(50.0f));
                kvcVar.s = bm.X1(floatValue, 0, bm.M(20.0f));
                kvcVar.w = bm.X1(floatValue, 0, 0);
                kvcVar.x = bm.X1(floatValue, 0, bm.M(-20.0f));
                kvcVar.y = bm.X1(floatValue, 0, bm.M(-40.0f));
                kvcVar.invalidate();
                return;
        }
    }
}
