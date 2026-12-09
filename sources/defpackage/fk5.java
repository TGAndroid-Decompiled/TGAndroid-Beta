package defpackage;

import android.animation.ValueAnimator;
public final class fk5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hk5 b;

    public fk5(hk5 hk5Var, byte b) {
        this.a = b;
        this.b = hk5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        rw1 rw1Var;
        cv cvVar;
        byte b = this.a;
        hk5 hk5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hk5Var.x = floatValue;
                hk5Var.e.setTranslationY(floatValue * bm.M(48.0f));
                hk5Var.e.setPadding(0, 0, 0, (int) (hk5Var.x * bm.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hk5Var.F = floatValue2;
                hk5Var.n.setScaleX(bm.U1(0.95f, 1.0f, floatValue2));
                hk5Var.n.setScaleY(bm.U1(0.95f, 1.0f, hk5Var.F));
                us1 us1Var = hk5Var.f;
                if (us1Var != null && (rw1Var = us1Var.a) != null && (cvVar = rw1Var.a4) != null) {
                    cvVar.setScaleX(bm.U1(1.0f, 0.95f, hk5Var.F));
                    hk5Var.f.a.a4.setScaleY(bm.U1(1.0f, 0.95f, hk5Var.F));
                }
                hk5Var.h.setAlpha(hk5Var.F);
                return;
        }
    }
}
