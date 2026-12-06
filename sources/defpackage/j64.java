package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class j64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n64 b;

    public j64(n64 n64Var, byte b) {
        this.a = b;
        this.b = n64Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n64 n64Var = this.b;
        switch (b) {
            case 0:
                n64Var.g(ul.b2(n64Var.N, n64Var.k0, n64Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n64Var.p0 = floatValue;
                n64Var.setAlpha(floatValue);
                m64 m64Var = n64Var.J;
                if (m64Var != null) {
                    m64Var.setScaleX(Utilities.i(n64Var.p0 * 1.25f, 1.0f, 0.0f) * ul.T1(0.9f, 1.0f, n64Var.l0));
                    n64Var.J.setScaleY(Utilities.i(n64Var.p0 * 1.25f, 1.0f, 0.0f) * ul.T1(0.9f, 1.0f, n64Var.l0));
                    n64Var.J.setAlpha(Math.max(0.0f, n64Var.p0 - 0.8f) * n64Var.l0 * 5.0f);
                }
                n64Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n64Var.l0 = floatValue2;
                m64 m64Var2 = n64Var.J;
                if (m64Var2 != null) {
                    m64Var2.setScaleX(Utilities.i(n64Var.p0 * 1.25f, 1.0f, 0.0f) * ul.T1(0.9f, 1.0f, floatValue2));
                    n64Var.J.setScaleY(Utilities.i(n64Var.p0 * 1.25f, 1.0f, 0.0f) * ul.T1(0.9f, 1.0f, n64Var.l0));
                    n64Var.J.setAlpha(Math.max(0.0f, n64Var.p0 - 0.8f) * n64Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                n64Var.k();
                return;
            case 4:
                n64Var.k();
                return;
            default:
                float b2 = ul.b2(n64Var.k0, n64Var.N, valueAnimator.getAnimatedFraction());
                n64Var.Q = b2;
                n64Var.g(b2);
                return;
        }
    }
}
