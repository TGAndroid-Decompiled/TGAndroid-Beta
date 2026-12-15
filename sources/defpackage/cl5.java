package defpackage;

import android.animation.ValueAnimator;
public final class cl5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final el5 b;

    public cl5(el5 el5Var, byte b) {
        this.a = b;
        this.b = el5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        el5 el5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el5Var.x = floatValue;
                el5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                el5Var.e.setPadding(0, 0, 0, (int) (el5Var.x * bm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el5Var.F = floatValue2;
                el5Var.n.setScaleX(bm.U1(0.95f, 1.0f, floatValue2));
                el5Var.n.setScaleY(bm.U1(0.95f, 1.0f, el5Var.F));
                ss1 ss1Var = el5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, el5Var.F));
                    el5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, el5Var.F));
                }
                el5Var.h.setAlpha(el5Var.F);
                return;
        }
    }
}
