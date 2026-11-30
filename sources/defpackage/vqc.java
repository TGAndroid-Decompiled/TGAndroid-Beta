package defpackage;

import android.animation.ValueAnimator;
public final class vqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wqc b;

    public vqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wqcVar.d = intValue;
                wqcVar.e = intValue;
                wqcVar.f = intValue;
                wqcVar.h = intValue;
                wqcVar.n = intValue;
                wqcVar.invalidate();
                return;
            default:
                wqcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wqcVar.d = hl.V1(floatValue, wqcVar.G, hl.M(56.0f));
                wqcVar.e = hl.V1(floatValue, wqcVar.G, hl.M(36.0f));
                wqcVar.f = hl.V1(floatValue, wqcVar.G, hl.M(60.0f));
                wqcVar.h = hl.V1(floatValue, wqcVar.G, hl.M(36.0f));
                wqcVar.n = hl.V1(floatValue, wqcVar.G, hl.M(64.0f));
                wqcVar.r = hl.V1(floatValue, 0, hl.M(50.0f));
                wqcVar.s = hl.V1(floatValue, 0, hl.M(20.0f));
                wqcVar.w = hl.V1(floatValue, 0, 0);
                wqcVar.x = hl.V1(floatValue, 0, hl.M(-20.0f));
                wqcVar.y = hl.V1(floatValue, 0, hl.M(-40.0f));
                wqcVar.invalidate();
                return;
        }
    }
}
