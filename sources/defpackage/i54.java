package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class i54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m54 b;

    public i54(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                m54Var.g(hm.Z1(m54Var.N, m54Var.k0, m54Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m54Var.p0 = floatValue;
                m54Var.setAlpha(floatValue);
                l54 l54Var = m54Var.J;
                if (l54Var != null) {
                    l54Var.setScaleX(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, m54Var.l0));
                    m54Var.J.setScaleY(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, m54Var.l0));
                    m54Var.J.setAlpha(Math.max(0.0f, m54Var.p0 - 0.8f) * m54Var.l0 * 5.0f);
                }
                m54Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m54Var.l0 = floatValue2;
                l54 l54Var2 = m54Var.J;
                if (l54Var2 != null) {
                    l54Var2.setScaleX(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, floatValue2));
                    m54Var.J.setScaleY(Utilities.i(m54Var.p0 * 1.25f, 1.0f, 0.0f) * hm.R1(0.9f, 1.0f, m54Var.l0));
                    m54Var.J.setAlpha(Math.max(0.0f, m54Var.p0 - 0.8f) * m54Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                m54Var.k();
                return;
            case 4:
                m54Var.k();
                return;
            default:
                float Z1 = hm.Z1(m54Var.k0, m54Var.N, valueAnimator.getAnimatedFraction());
                m54Var.Q = Z1;
                m54Var.g(Z1);
                return;
        }
    }
}
