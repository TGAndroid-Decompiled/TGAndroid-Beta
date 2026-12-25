package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class db4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hb4 b;

    public db4(hb4 hb4Var, byte b) {
        this.a = b;
        this.b = hb4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hb4 hb4Var = this.b;
        switch (b) {
            case 0:
                hb4Var.g(cn.d2(hb4Var.Q, hb4Var.n0, hb4Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb4Var.s0 = floatValue;
                hb4Var.setAlpha(floatValue);
                gb4 gb4Var = hb4Var.M;
                if (gb4Var != null) {
                    gb4Var.setScaleX(Utilities.i(hb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, hb4Var.o0));
                    hb4Var.M.setScaleY(Utilities.i(hb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, hb4Var.o0));
                    hb4Var.M.setAlpha(Math.max(0.0f, hb4Var.s0 - 0.8f) * hb4Var.o0 * 5.0f);
                }
                hb4Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb4Var.o0 = floatValue2;
                gb4 gb4Var2 = hb4Var.M;
                if (gb4Var2 != null) {
                    gb4Var2.setScaleX(Utilities.i(hb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, floatValue2));
                    hb4Var.M.setScaleY(Utilities.i(hb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, hb4Var.o0));
                    hb4Var.M.setAlpha(Math.max(0.0f, hb4Var.s0 - 0.8f) * hb4Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                hb4Var.k();
                return;
            case 4:
                hb4Var.k();
                return;
            default:
                float d2 = cn.d2(hb4Var.n0, hb4Var.Q, valueAnimator.getAnimatedFraction());
                hb4Var.T = d2;
                hb4Var.g(d2);
                return;
        }
    }
}
