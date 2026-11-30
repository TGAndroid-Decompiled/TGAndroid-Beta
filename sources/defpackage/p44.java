package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class p44 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t44 b;

    public p44(t44 t44Var, byte b) {
        this.a = b;
        this.b = t44Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t44 t44Var = this.b;
        switch (b) {
            case 0:
                t44Var.g(hl.a2(t44Var.N, t44Var.k0, t44Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t44Var.p0 = floatValue;
                t44Var.setAlpha(floatValue);
                s44 s44Var = t44Var.J;
                if (s44Var != null) {
                    s44Var.setScaleX(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, t44Var.l0));
                    t44Var.J.setScaleY(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, t44Var.l0));
                    t44Var.J.setAlpha(Math.max(0.0f, t44Var.p0 - 0.8f) * t44Var.l0 * 5.0f);
                }
                t44Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t44Var.l0 = floatValue2;
                s44 s44Var2 = t44Var.J;
                if (s44Var2 != null) {
                    s44Var2.setScaleX(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, floatValue2));
                    t44Var.J.setScaleY(Utilities.i(t44Var.p0 * 1.25f, 1.0f, 0.0f) * hl.S1(0.9f, 1.0f, t44Var.l0));
                    t44Var.J.setAlpha(Math.max(0.0f, t44Var.p0 - 0.8f) * t44Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                t44Var.k();
                return;
            case 4:
                t44Var.k();
                return;
            default:
                float a2 = hl.a2(t44Var.k0, t44Var.N, valueAnimator.getAnimatedFraction());
                t44Var.Q = a2;
                t44Var.g(a2);
                return;
        }
    }
}
