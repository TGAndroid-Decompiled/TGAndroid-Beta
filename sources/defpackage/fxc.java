package defpackage;

import android.animation.ValueAnimator;
public final class fxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gxc b;

    public fxc(gxc gxcVar, byte b) {
        this.a = b;
        this.b = gxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gxc gxcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gxcVar.d = intValue;
                gxcVar.e = intValue;
                gxcVar.f = intValue;
                gxcVar.h = intValue;
                gxcVar.n = intValue;
                gxcVar.invalidate();
                return;
            default:
                gxcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxcVar.d = bm.X1(floatValue, gxcVar.G, bm.M(56.0f));
                gxcVar.e = bm.X1(floatValue, gxcVar.G, bm.M(36.0f));
                gxcVar.f = bm.X1(floatValue, gxcVar.G, bm.M(60.0f));
                gxcVar.h = bm.X1(floatValue, gxcVar.G, bm.M(36.0f));
                gxcVar.n = bm.X1(floatValue, gxcVar.G, bm.M(64.0f));
                gxcVar.r = bm.X1(floatValue, 0, bm.M(50.0f));
                gxcVar.s = bm.X1(floatValue, 0, bm.M(20.0f));
                gxcVar.w = bm.X1(floatValue, 0, 0);
                gxcVar.x = bm.X1(floatValue, 0, bm.M(-20.0f));
                gxcVar.y = bm.X1(floatValue, 0, bm.M(-40.0f));
                gxcVar.invalidate();
                return;
        }
    }
}
