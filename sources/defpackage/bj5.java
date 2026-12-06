package defpackage;

import android.animation.ValueAnimator;
public final class bj5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dj5 b;

    public bj5(dj5 dj5Var, byte b) {
        this.a = b;
        this.b = dj5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        nw1 nw1Var;
        xu xuVar;
        byte b = this.a;
        dj5 dj5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dj5Var.x = floatValue;
                dj5Var.e.setTranslationY(floatValue * ul.M(48.0f));
                dj5Var.e.setPadding(0, 0, 0, (int) (dj5Var.x * ul.M(48.0f)));
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dj5Var.F = floatValue2;
                dj5Var.n.setScaleX(ul.T1(0.95f, 1.0f, floatValue2));
                dj5Var.n.setScaleY(ul.T1(0.95f, 1.0f, dj5Var.F));
                ps1 ps1Var = dj5Var.f;
                if (ps1Var != null && (nw1Var = ps1Var.a) != null && (xuVar = nw1Var.a4) != null) {
                    xuVar.setScaleX(ul.T1(1.0f, 0.95f, dj5Var.F));
                    dj5Var.f.a.a4.setScaleY(ul.T1(1.0f, 0.95f, dj5Var.F));
                }
                dj5Var.h.setAlpha(dj5Var.F);
                return;
        }
    }
}
