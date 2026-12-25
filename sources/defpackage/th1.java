package defpackage;

import android.animation.ValueAnimator;
public final class th1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uh1 b;

    public th1(uh1 uh1Var, byte b) {
        this.a = b;
        this.b = uh1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uh1 uh1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh1Var.n = floatValue;
                uh1Var.f.setTranslationX(floatValue * cn.M(16.0f));
                uh1Var.d.setAlpha(uh1Var.n);
                return;
            default:
                uh1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = d7c.t6;
                z6c z6cVar = uh1Var.b;
                int f = mr2.f(uh1Var.J, d7c.u0(i, z6cVar), d7c.u0(d7c.h6, z6cVar));
                uh1Var.e.b(f);
                uh1Var.f.setTextColor(f);
                return;
        }
    }
}
