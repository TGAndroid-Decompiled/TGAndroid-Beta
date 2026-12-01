package defpackage;

import android.animation.ValueAnimator;
public final class ef1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ff1 b;

    public ef1(ff1 ff1Var, byte b) {
        this.a = b;
        this.b = ff1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ff1 ff1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff1Var.n = floatValue;
                ff1Var.f.setTranslationX(floatValue * gl.M(16.0f));
                ff1Var.d.setAlpha(ff1Var.n);
                return;
            default:
                ff1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = zsb.z6;
                vsb vsbVar = ff1Var.b;
                int f = yn2.f(ff1Var.F, zsb.v0(i, vsbVar), zsb.v0(zsb.n6, vsbVar));
                ff1Var.e.b(f);
                ff1Var.f.setTextColor(f);
                return;
        }
    }
}
