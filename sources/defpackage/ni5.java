package defpackage;

import android.animation.ValueAnimator;
public final class ni5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pi5 b;

    public ni5(pi5 pi5Var, byte b) {
        this.a = b;
        this.b = pi5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jw1 jw1Var;
        su suVar;
        byte b = this.a;
        pi5 pi5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pi5Var.x = floatValue;
                pi5Var.e.setTranslationY(floatValue * pl.M(48.0f));
                pi5Var.e.setPadding(0, 0, 0, (int) (pi5Var.x * pl.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pi5Var.F = floatValue2;
                pi5Var.n.setScaleX(pl.T1(0.95f, 1.0f, floatValue2));
                pi5Var.n.setScaleY(pl.T1(0.95f, 1.0f, pi5Var.F));
                ks1 ks1Var = pi5Var.f;
                if (ks1Var != null && (jw1Var = ks1Var.a) != null && (suVar = jw1Var.a4) != null) {
                    suVar.setScaleX(pl.T1(1.0f, 0.95f, pi5Var.F));
                    pi5Var.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, pi5Var.F));
                }
                pi5Var.h.setAlpha(pi5Var.F);
                return;
        }
    }
}
