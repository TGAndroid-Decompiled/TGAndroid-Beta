package defpackage;

import android.animation.ValueAnimator;
public final class vi5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xi5 b;

    public vi5(xi5 xi5Var, byte b) {
        this.a = b;
        this.b = xi5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        iw1 iw1Var;
        su suVar;
        byte b = this.a;
        xi5 xi5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi5Var.x = floatValue;
                xi5Var.e.setTranslationY(floatValue * pl.M(48.0f));
                xi5Var.e.setPadding(0, 0, 0, (int) (xi5Var.x * pl.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi5Var.F = floatValue2;
                xi5Var.n.setScaleX(pl.T1(0.95f, 1.0f, floatValue2));
                xi5Var.n.setScaleY(pl.T1(0.95f, 1.0f, xi5Var.F));
                js1 js1Var = xi5Var.f;
                if (js1Var != null && (iw1Var = js1Var.a) != null && (suVar = iw1Var.a4) != null) {
                    suVar.setScaleX(pl.T1(1.0f, 0.95f, xi5Var.F));
                    xi5Var.f.a.a4.setScaleY(pl.T1(1.0f, 0.95f, xi5Var.F));
                }
                xi5Var.h.setAlpha(xi5Var.F);
                return;
        }
    }
}
