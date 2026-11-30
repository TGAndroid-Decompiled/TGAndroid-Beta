package defpackage;

import android.animation.ValueAnimator;
public final class se1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final te1 b;

    public se1(te1 te1Var, byte b) {
        this.a = b;
        this.b = te1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        te1 te1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                te1Var.n = floatValue;
                te1Var.f.setTranslationX(floatValue * gl.M(16.0f));
                te1Var.d.setAlpha(te1Var.n);
                return;
            default:
                te1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = pqb.z6;
                kqb kqbVar = te1Var.b;
                int f = en2.f(te1Var.F, pqb.v0(i, kqbVar), pqb.v0(pqb.n6, kqbVar));
                te1Var.e.b(f);
                te1Var.f.setTextColor(f);
                return;
        }
    }
}
