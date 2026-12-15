package defpackage;

import android.animation.ValueAnimator;
public final class cxc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dxc b;

    public cxc(dxc dxcVar, byte b) {
        this.a = b;
        this.b = dxcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dxc dxcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                dxcVar.d = intValue;
                dxcVar.e = intValue;
                dxcVar.f = intValue;
                dxcVar.h = intValue;
                dxcVar.n = intValue;
                dxcVar.invalidate();
                return;
            default:
                dxcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dxcVar.d = bm.X1(floatValue, dxcVar.G, bm.M(56.0f));
                dxcVar.e = bm.X1(floatValue, dxcVar.G, bm.M(36.0f));
                dxcVar.f = bm.X1(floatValue, dxcVar.G, bm.M(60.0f));
                dxcVar.h = bm.X1(floatValue, dxcVar.G, bm.M(36.0f));
                dxcVar.n = bm.X1(floatValue, dxcVar.G, bm.M(64.0f));
                dxcVar.r = bm.X1(floatValue, 0, bm.M(50.0f));
                dxcVar.s = bm.X1(floatValue, 0, bm.M(20.0f));
                dxcVar.w = bm.X1(floatValue, 0, 0);
                dxcVar.x = bm.X1(floatValue, 0, bm.M(-20.0f));
                dxcVar.y = bm.X1(floatValue, 0, bm.M(-40.0f));
                dxcVar.invalidate();
                return;
        }
    }
}
