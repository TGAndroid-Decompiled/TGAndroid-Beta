package defpackage;

import android.animation.ValueAnimator;
public final class tf1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uf1 b;

    public tf1(uf1 uf1Var, byte b) {
        this.a = b;
        this.b = uf1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uf1 uf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf1Var.n = floatValue;
                uf1Var.f.setTranslationX(floatValue * pm.M(16.0f));
                uf1Var.d.setAlpha(uf1Var.n);
                return;
            default:
                uf1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = ave.t6;
                wue wueVar = uf1Var.b;
                int f = en2.f(uf1Var.J, ave.u0(i, wueVar), ave.u0(ave.h6, wueVar));
                uf1Var.e.b(f);
                uf1Var.f.setTextColor(f);
                return;
        }
    }
}
