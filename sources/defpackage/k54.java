package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class k54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o54 b;

    public k54(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 0:
                o54Var.g(gl.a2(o54Var.N, o54Var.k0, o54Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o54Var.p0 = floatValue;
                o54Var.setAlpha(floatValue);
                n54 n54Var = o54Var.J;
                if (n54Var != null) {
                    n54Var.setScaleX(Utilities.i(o54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, o54Var.l0));
                    o54Var.J.setScaleY(Utilities.i(o54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, o54Var.l0));
                    o54Var.J.setAlpha(Math.max(0.0f, o54Var.p0 - 0.8f) * o54Var.l0 * 5.0f);
                }
                o54Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o54Var.l0 = floatValue2;
                n54 n54Var2 = o54Var.J;
                if (n54Var2 != null) {
                    n54Var2.setScaleX(Utilities.i(o54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, floatValue2));
                    o54Var.J.setScaleY(Utilities.i(o54Var.p0 * 1.25f, 1.0f, 0.0f) * gl.S1(0.9f, 1.0f, o54Var.l0));
                    o54Var.J.setAlpha(Math.max(0.0f, o54Var.p0 - 0.8f) * o54Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                o54Var.k();
                return;
            case 4:
                o54Var.k();
                return;
            default:
                float a2 = gl.a2(o54Var.k0, o54Var.N, valueAnimator.getAnimatedFraction());
                o54Var.Q = a2;
                o54Var.g(a2);
                return;
        }
    }
}
