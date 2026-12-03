package defpackage;

import android.animation.ValueAnimator;
public final class rf1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sf1 b;

    public rf1(sf1 sf1Var, byte b) {
        this.a = b;
        this.b = sf1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sf1 sf1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf1Var.n = floatValue;
                sf1Var.f.setTranslationX(floatValue * ol.M(16.0f));
                sf1Var.d.setAlpha(sf1Var.n);
                return;
            default:
                sf1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = wtb.z6;
                rtb rtbVar = sf1Var.b;
                int f = lo2.f(sf1Var.F, wtb.v0(i, rtbVar), wtb.v0(wtb.n6, rtbVar));
                sf1Var.e.b(f);
                sf1Var.f.setTextColor(f);
                return;
        }
    }
}
