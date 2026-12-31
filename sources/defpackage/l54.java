package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class l54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p54 b;

    public l54(p54 p54Var, byte b) {
        this.a = b;
        this.b = p54Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                p54Var.g(pm.d2(p54Var.Q, p54Var.n0, p54Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p54Var.s0 = floatValue;
                p54Var.setAlpha(floatValue);
                o54 o54Var = p54Var.M;
                if (o54Var != null) {
                    o54Var.setScaleX(Utilities.i(p54Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, p54Var.o0));
                    p54Var.M.setScaleY(Utilities.i(p54Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, p54Var.o0));
                    p54Var.M.setAlpha(Math.max(0.0f, p54Var.s0 - 0.8f) * p54Var.o0 * 5.0f);
                }
                p54Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p54Var.o0 = floatValue2;
                o54 o54Var2 = p54Var.M;
                if (o54Var2 != null) {
                    o54Var2.setScaleX(Utilities.i(p54Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, floatValue2));
                    p54Var.M.setScaleY(Utilities.i(p54Var.s0 * 1.25f, 1.0f, 0.0f) * pm.V1(0.9f, 1.0f, p54Var.o0));
                    p54Var.M.setAlpha(Math.max(0.0f, p54Var.s0 - 0.8f) * p54Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                p54Var.k();
                return;
            case 4:
                p54Var.k();
                return;
            default:
                float d2 = pm.d2(p54Var.n0, p54Var.Q, valueAnimator.getAnimatedFraction());
                p54Var.T = d2;
                p54Var.g(d2);
                return;
        }
    }
}
