package defpackage;

import android.animation.ValueAnimator;
public final class usc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vsc b;

    public usc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vscVar.d = intValue;
                vscVar.e = intValue;
                vscVar.f = intValue;
                vscVar.h = intValue;
                vscVar.n = intValue;
                vscVar.invalidate();
                return;
            default:
                vscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.d = ol.V1(floatValue, vscVar.G, ol.M(56.0f));
                vscVar.e = ol.V1(floatValue, vscVar.G, ol.M(36.0f));
                vscVar.f = ol.V1(floatValue, vscVar.G, ol.M(60.0f));
                vscVar.h = ol.V1(floatValue, vscVar.G, ol.M(36.0f));
                vscVar.n = ol.V1(floatValue, vscVar.G, ol.M(64.0f));
                vscVar.r = ol.V1(floatValue, 0, ol.M(50.0f));
                vscVar.s = ol.V1(floatValue, 0, ol.M(20.0f));
                vscVar.w = ol.V1(floatValue, 0, 0);
                vscVar.x = ol.V1(floatValue, 0, ol.M(-20.0f));
                vscVar.y = ol.V1(floatValue, 0, ol.M(-40.0f));
                vscVar.invalidate();
                return;
        }
    }
}
