package defpackage;

import android.animation.ValueAnimator;
public final class el5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gl5 b;

    public el5(gl5 gl5Var, byte b) {
        this.a = b;
        this.b = gl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        gl5 gl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl5Var.x = floatValue;
                gl5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                gl5Var.e.setPadding(0, 0, 0, (int) (gl5Var.x * bm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl5Var.F = floatValue2;
                gl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, floatValue2));
                gl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, gl5Var.F));
                ss1 ss1Var = gl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, gl5Var.F));
                    gl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, gl5Var.F));
                }
                gl5Var.h.setAlpha(gl5Var.F);
                return;
        }
    }
}
