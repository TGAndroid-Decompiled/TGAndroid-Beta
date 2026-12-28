package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class j74 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n74 b;

    public j74(n74 n74Var, byte b) {
        this.a = b;
        this.b = n74Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n74 n74Var = this.b;
        switch (b) {
            case 0:
                n74Var.g(nm.d2(n74Var.Q, n74Var.n0, n74Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n74Var.s0 = floatValue;
                n74Var.setAlpha(floatValue);
                m74 m74Var = n74Var.M;
                if (m74Var != null) {
                    m74Var.setScaleX(Utilities.i(n74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, n74Var.o0));
                    n74Var.M.setScaleY(Utilities.i(n74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, n74Var.o0));
                    n74Var.M.setAlpha(Math.max(0.0f, n74Var.s0 - 0.8f) * n74Var.o0 * 5.0f);
                }
                n74Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n74Var.o0 = floatValue2;
                m74 m74Var2 = n74Var.M;
                if (m74Var2 != null) {
                    m74Var2.setScaleX(Utilities.i(n74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, floatValue2));
                    n74Var.M.setScaleY(Utilities.i(n74Var.s0 * 1.25f, 1.0f, 0.0f) * nm.V1(0.9f, 1.0f, n74Var.o0));
                    n74Var.M.setAlpha(Math.max(0.0f, n74Var.s0 - 0.8f) * n74Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                n74Var.k();
                return;
            case 4:
                n74Var.k();
                return;
            default:
                float d2 = nm.d2(n74Var.n0, n74Var.Q, valueAnimator.getAnimatedFraction());
                n74Var.T = d2;
                n74Var.g(d2);
                return;
        }
    }
}
