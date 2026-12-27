package defpackage;

import android.animation.ValueAnimator;
public final class uq5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wq5 b;

    public uq5(wq5 wq5Var, byte b) {
        this.a = b;
        this.b = wq5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        zx1 zx1Var;
        cw cwVar;
        byte b = this.a;
        wq5 wq5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq5Var.x = floatValue;
                wq5Var.e.setTranslationY(floatValue * an.M(48.0f));
                wq5Var.e.setPadding(0, 0, 0, (int) (wq5Var.x * an.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq5Var.I = floatValue2;
                wq5Var.n.setScaleX(an.V1(0.95f, 1.0f, floatValue2));
                wq5Var.n.setScaleY(an.V1(0.95f, 1.0f, wq5Var.I));
                au1 au1Var = wq5Var.f;
                if (au1Var != null && (zx1Var = au1Var.a) != null && (cwVar = zx1Var.e4) != null) {
                    cwVar.setScaleX(an.V1(1.0f, 0.95f, wq5Var.I));
                    wq5Var.f.a.e4.setScaleY(an.V1(1.0f, 0.95f, wq5Var.I));
                }
                wq5Var.h.setAlpha(wq5Var.I);
                return;
        }
    }
}
