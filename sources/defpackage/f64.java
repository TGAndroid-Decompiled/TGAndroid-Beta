package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class f64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final j64 b;

    public f64(j64 j64Var, byte b) {
        this.a = b;
        this.b = j64Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j64 j64Var = this.b;
        switch (b) {
            case 0:
                j64Var.g(ol.a2(j64Var.N, j64Var.k0, j64Var.S.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j64Var.p0 = floatValue;
                j64Var.setAlpha(floatValue);
                i64 i64Var = j64Var.J;
                if (i64Var != null) {
                    i64Var.setScaleX(Utilities.i(j64Var.p0 * 1.25f, 1.0f, 0.0f) * ol.S1(0.9f, 1.0f, j64Var.l0));
                    j64Var.J.setScaleY(Utilities.i(j64Var.p0 * 1.25f, 1.0f, 0.0f) * ol.S1(0.9f, 1.0f, j64Var.l0));
                    j64Var.J.setAlpha(Math.max(0.0f, j64Var.p0 - 0.8f) * j64Var.l0 * 5.0f);
                }
                j64Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j64Var.l0 = floatValue2;
                i64 i64Var2 = j64Var.J;
                if (i64Var2 != null) {
                    i64Var2.setScaleX(Utilities.i(j64Var.p0 * 1.25f, 1.0f, 0.0f) * ol.S1(0.9f, 1.0f, floatValue2));
                    j64Var.J.setScaleY(Utilities.i(j64Var.p0 * 1.25f, 1.0f, 0.0f) * ol.S1(0.9f, 1.0f, j64Var.l0));
                    j64Var.J.setAlpha(Math.max(0.0f, j64Var.p0 - 0.8f) * j64Var.l0 * 5.0f);
                    return;
                }
                return;
            case 3:
                j64Var.k();
                return;
            case 4:
                j64Var.k();
                return;
            default:
                float a2 = ol.a2(j64Var.k0, j64Var.N, valueAnimator.getAnimatedFraction());
                j64Var.Q = a2;
                j64Var.g(a2);
                return;
        }
    }
}
