package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class fb4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jb4 b;

    public fb4(jb4 jb4Var, byte b) {
        this.a = b;
        this.b = jb4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jb4 jb4Var = this.b;
        switch (b) {
            case 0:
                jb4Var.g(cn.d2(jb4Var.Q, jb4Var.n0, jb4Var.V.getAnimatedFraction()));
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jb4Var.s0 = floatValue;
                jb4Var.setAlpha(floatValue);
                ib4 ib4Var = jb4Var.M;
                if (ib4Var != null) {
                    ib4Var.setScaleX(Utilities.i(jb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, jb4Var.o0));
                    jb4Var.M.setScaleY(Utilities.i(jb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, jb4Var.o0));
                    jb4Var.M.setAlpha(Math.max(0.0f, jb4Var.s0 - 0.8f) * jb4Var.o0 * 5.0f);
                }
                jb4Var.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jb4Var.o0 = floatValue2;
                ib4 ib4Var2 = jb4Var.M;
                if (ib4Var2 != null) {
                    ib4Var2.setScaleX(Utilities.i(jb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, floatValue2));
                    jb4Var.M.setScaleY(Utilities.i(jb4Var.s0 * 1.25f, 1.0f, 0.0f) * cn.V1(0.9f, 1.0f, jb4Var.o0));
                    jb4Var.M.setAlpha(Math.max(0.0f, jb4Var.s0 - 0.8f) * jb4Var.o0 * 5.0f);
                    return;
                }
                return;
            case 3:
                jb4Var.k();
                return;
            case 4:
                jb4Var.k();
                return;
            default:
                float d2 = cn.d2(jb4Var.n0, jb4Var.Q, valueAnimator.getAnimatedFraction());
                jb4Var.T = d2;
                jb4Var.g(d2);
                return;
        }
    }
}
