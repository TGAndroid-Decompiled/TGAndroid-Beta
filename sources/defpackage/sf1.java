package defpackage;

import android.animation.ValueAnimator;
public final class sf1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tf1 b;

    public sf1(tf1 tf1Var, byte b) {
        this.a = b;
        this.b = tf1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tf1 tf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tf1Var.n = floatValue;
                tf1Var.f.setTranslationX(floatValue * pl.M(16.0f));
                tf1Var.d.setAlpha(tf1Var.n);
                return;
            default:
                tf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = wtb.z6;
                stb stbVar = tf1Var.b;
                int f = mo2.f(tf1Var.F, wtb.v0(i, stbVar), wtb.v0(wtb.n6, stbVar));
                tf1Var.e.b(f);
                tf1Var.f.setTextColor(f);
                return;
        }
    }
}
