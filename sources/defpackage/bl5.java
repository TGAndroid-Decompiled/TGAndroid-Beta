package defpackage;

import android.animation.ValueAnimator;
public final class bl5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dl5 b;

    public bl5(dl5 dl5Var, byte b) {
        this.a = b;
        this.b = dl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ow1 ow1Var;
        cv cvVar;
        byte b = this.a;
        dl5 dl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl5Var.x = floatValue;
                dl5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                dl5Var.e.setPadding(0, 0, 0, (int) (dl5Var.x * bm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl5Var.F = floatValue2;
                dl5Var.n.setScaleX(bm.U1(0.95f, 1.0f, floatValue2));
                dl5Var.n.setScaleY(bm.U1(0.95f, 1.0f, dl5Var.F));
                ss1 ss1Var = dl5Var.f;
                if (ss1Var != null && (ow1Var = ss1Var.a) != null && (cvVar = ow1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, dl5Var.F));
                    dl5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, dl5Var.F));
                }
                dl5Var.h.setAlpha(dl5Var.F);
                return;
        }
    }
}
