package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class l64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p64 b;

    public l64(p64 p64Var, byte b) {
        this.a = b;
        this.b = p64Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p64 p64Var = this.b;
        switch (b) {
            case 0:
                p64Var.g(am.c2(p64Var.N, p64Var.k0, p64Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p64Var.p0 = floatValue;
                p64Var.setAlpha(floatValue);
                o64 o64Var = p64Var.J;
                if (o64Var != null) {
                    o64Var.setScaleX(Utilities.i(p64Var.p0 * 1.25f, 1.0f, 0.0f) * am.U1(0.9f, 1.0f, p64Var.l0));
                    p64Var.J.setScaleY(Utilities.i(p64Var.p0 * 1.25f, 1.0f, 0.0f) * am.U1(0.9f, 1.0f, p64Var.l0));
                    p64Var.J.setAlpha(Math.max(0.0f, p64Var.p0 - 0.8f) * p64Var.l0 * 5.0f);
                }
                p64Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p64Var.l0 = floatValue2;
                o64 o64Var2 = p64Var.J;
                if (o64Var2 != null) {
                    o64Var2.setScaleX(Utilities.i(p64Var.p0 * 1.25f, 1.0f, 0.0f) * am.U1(0.9f, 1.0f, floatValue2));
                    p64Var.J.setScaleY(Utilities.i(p64Var.p0 * 1.25f, 1.0f, 0.0f) * am.U1(0.9f, 1.0f, p64Var.l0));
                    p64Var.J.setAlpha(Math.max(0.0f, p64Var.p0 - 0.8f) * p64Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                p64Var.k();
                return;
            case 4:
                p64Var.k();
                return;
            default:
                float c2 = am.c2(p64Var.k0, p64Var.N, valueAnimator.getAnimatedFraction());
                p64Var.Q = c2;
                p64Var.g(c2);
                return;
        }
    }
}
