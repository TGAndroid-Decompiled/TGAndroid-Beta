package defpackage;

import android.animation.ValueAnimator;
public final class lpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mpc b;

    public lpc(mpc mpcVar, byte b) {
        this.a = b;
        this.b = mpcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mpc mpcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mpcVar.d = intValue;
                mpcVar.e = intValue;
                mpcVar.f = intValue;
                mpcVar.h = intValue;
                mpcVar.n = intValue;
                mpcVar.invalidate();
                return;
            default:
                mpcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mpcVar.d = gl.V1(floatValue, mpcVar.G, gl.M(56.0f));
                mpcVar.e = gl.V1(floatValue, mpcVar.G, gl.M(36.0f));
                mpcVar.f = gl.V1(floatValue, mpcVar.G, gl.M(60.0f));
                mpcVar.h = gl.V1(floatValue, mpcVar.G, gl.M(36.0f));
                mpcVar.n = gl.V1(floatValue, mpcVar.G, gl.M(64.0f));
                mpcVar.r = gl.V1(floatValue, 0, gl.M(50.0f));
                mpcVar.s = gl.V1(floatValue, 0, gl.M(20.0f));
                mpcVar.w = gl.V1(floatValue, 0, 0);
                mpcVar.x = gl.V1(floatValue, 0, gl.M(-20.0f));
                mpcVar.y = gl.V1(floatValue, 0, gl.M(-40.0f));
                mpcVar.invalidate();
                return;
        }
    }
}
