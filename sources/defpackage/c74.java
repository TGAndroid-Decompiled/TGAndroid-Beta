package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class c74 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g74 b;

    public c74(g74 g74Var, byte b) {
        this.a = b;
        this.b = g74Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g74 g74Var = this.b;
        switch (b) {
            case 0:
                g74Var.g(bm.c2(g74Var.N, g74Var.k0, g74Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g74Var.p0 = floatValue;
                g74Var.setAlpha(floatValue);
                f74 f74Var = g74Var.J;
                if (f74Var != null) {
                    f74Var.setScaleX(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, g74Var.l0));
                    g74Var.J.setScaleY(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, g74Var.l0));
                    g74Var.J.setAlpha(Math.max(0.0f, g74Var.p0 - 0.8f) * g74Var.l0 * 5.0f);
                }
                g74Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g74Var.l0 = floatValue2;
                f74 f74Var2 = g74Var.J;
                if (f74Var2 != null) {
                    f74Var2.setScaleX(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, floatValue2));
                    g74Var.J.setScaleY(Utilities.i(g74Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, g74Var.l0));
                    g74Var.J.setAlpha(Math.max(0.0f, g74Var.p0 - 0.8f) * g74Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                g74Var.k();
                return;
            case 4:
                g74Var.k();
                return;
            default:
                float c2 = bm.c2(g74Var.k0, g74Var.N, valueAnimator.getAnimatedFraction());
                g74Var.Q = c2;
                g74Var.g(c2);
                return;
        }
    }
}
