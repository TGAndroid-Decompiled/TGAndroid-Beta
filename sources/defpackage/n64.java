package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class n64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final r64 b;

    public n64(r64 r64Var, byte b) {
        this.a = b;
        this.b = r64Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r64 r64Var = this.b;
        switch (b) {
            case 0:
                r64Var.g(bm.c2(r64Var.N, r64Var.k0, r64Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r64Var.p0 = floatValue;
                r64Var.setAlpha(floatValue);
                q64 q64Var = r64Var.J;
                if (q64Var != null) {
                    q64Var.setScaleX(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, r64Var.l0));
                    r64Var.J.setScaleY(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, r64Var.l0));
                    r64Var.J.setAlpha(Math.max(0.0f, r64Var.p0 - 0.8f) * r64Var.l0 * 5.0f);
                }
                r64Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r64Var.l0 = floatValue2;
                q64 q64Var2 = r64Var.J;
                if (q64Var2 != null) {
                    q64Var2.setScaleX(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, floatValue2));
                    r64Var.J.setScaleY(Utilities.i(r64Var.p0 * 1.25f, 1.0f, 0.0f) * bm.U1(0.9f, 1.0f, r64Var.l0));
                    r64Var.J.setAlpha(Math.max(0.0f, r64Var.p0 - 0.8f) * r64Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                r64Var.k();
                return;
            case 4:
                r64Var.k();
                return;
            default:
                float c2 = bm.c2(r64Var.k0, r64Var.N, valueAnimator.getAnimatedFraction());
                r64Var.Q = c2;
                r64Var.g(c2);
                return;
        }
    }
}
