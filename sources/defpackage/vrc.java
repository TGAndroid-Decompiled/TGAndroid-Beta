package defpackage;

import android.animation.ValueAnimator;
public final class vrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wrc b;

    public vrc(wrc wrcVar, byte b) {
        this.a = b;
        this.b = wrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wrc wrcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wrcVar.d = intValue;
                wrcVar.e = intValue;
                wrcVar.f = intValue;
                wrcVar.h = intValue;
                wrcVar.n = intValue;
                wrcVar.invalidate();
                return;
            default:
                wrcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wrcVar.d = gl.V1(floatValue, wrcVar.G, gl.M(56.0f));
                wrcVar.e = gl.V1(floatValue, wrcVar.G, gl.M(36.0f));
                wrcVar.f = gl.V1(floatValue, wrcVar.G, gl.M(60.0f));
                wrcVar.h = gl.V1(floatValue, wrcVar.G, gl.M(36.0f));
                wrcVar.n = gl.V1(floatValue, wrcVar.G, gl.M(64.0f));
                wrcVar.r = gl.V1(floatValue, 0, gl.M(50.0f));
                wrcVar.s = gl.V1(floatValue, 0, gl.M(20.0f));
                wrcVar.w = gl.V1(floatValue, 0, 0);
                wrcVar.x = gl.V1(floatValue, 0, gl.M(-20.0f));
                wrcVar.y = gl.V1(floatValue, 0, gl.M(-40.0f));
                wrcVar.invalidate();
                return;
        }
    }
}
