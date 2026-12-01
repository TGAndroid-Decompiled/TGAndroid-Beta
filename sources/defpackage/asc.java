package defpackage;

import android.animation.ValueAnimator;
public final class asc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bsc b;

    public asc(bsc bscVar, byte b) {
        this.a = b;
        this.b = bscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bsc bscVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bscVar.d = intValue;
                bscVar.e = intValue;
                bscVar.f = intValue;
                bscVar.h = intValue;
                bscVar.n = intValue;
                bscVar.invalidate();
                return;
            default:
                bscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bscVar.d = gl.V1(floatValue, bscVar.G, gl.M(56.0f));
                bscVar.e = gl.V1(floatValue, bscVar.G, gl.M(36.0f));
                bscVar.f = gl.V1(floatValue, bscVar.G, gl.M(60.0f));
                bscVar.h = gl.V1(floatValue, bscVar.G, gl.M(36.0f));
                bscVar.n = gl.V1(floatValue, bscVar.G, gl.M(64.0f));
                bscVar.r = gl.V1(floatValue, 0, gl.M(50.0f));
                bscVar.s = gl.V1(floatValue, 0, gl.M(20.0f));
                bscVar.w = gl.V1(floatValue, 0, 0);
                bscVar.x = gl.V1(floatValue, 0, gl.M(-20.0f));
                bscVar.y = gl.V1(floatValue, 0, gl.M(-40.0f));
                bscVar.invalidate();
                return;
        }
    }
}
