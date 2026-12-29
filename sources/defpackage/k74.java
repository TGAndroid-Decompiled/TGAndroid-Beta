package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class k74 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o74 b;

    public k74(o74 o74Var, byte b) {
        this.a = b;
        this.b = o74Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o74 o74Var = this.b;
        switch (b) {
            case 0:
                o74Var.g(nm.d2(o74Var.Q, o74Var.n0, o74Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o74Var.s0 = floatValue;
                o74Var.setAlpha(floatValue);
                n74 n74Var = o74Var.M;
                if (n74Var != null) {
                    n74Var.setScaleX(Utilities.i(o74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, o74Var.o0));
                    o74Var.M.setScaleY(Utilities.i(o74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, o74Var.o0));
                    o74Var.M.setAlpha(Math.max(0.0f, o74Var.s0 - 0.8f) * o74Var.o0 * 5.0f);
                }
                o74Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o74Var.o0 = floatValue2;
                n74 n74Var2 = o74Var.M;
                if (n74Var2 != null) {
                    n74Var2.setScaleX(Utilities.i(o74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, floatValue2));
                    o74Var.M.setScaleY(Utilities.i(o74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, o74Var.o0));
                    o74Var.M.setAlpha(Math.max(0.0f, o74Var.s0 - 0.8f) * o74Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                o74Var.k();
                return;
            case 4:
                o74Var.k();
                return;
            default:
                float d2 = nm.d2(o74Var.n0, o74Var.Q, valueAnimator.getAnimatedFraction());
                o74Var.T = d2;
                o74Var.g(d2);
                return;
        }
    }
}
