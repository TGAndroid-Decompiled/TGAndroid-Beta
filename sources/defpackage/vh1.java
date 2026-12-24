package defpackage;

import android.animation.ValueAnimator;
public final class vh1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wh1 b;

    public vh1(wh1 wh1Var, byte b) {
        this.a = b;
        this.b = wh1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wh1 wh1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh1Var.n = floatValue;
                wh1Var.f.setTranslationX(floatValue * cn.M(16.0f));
                wh1Var.d.setAlpha(wh1Var.n);
                return;
            default:
                wh1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = l8c.t6;
                h8c h8cVar = wh1Var.b;
                int f = or2.f(wh1Var.J, l8c.u0(i, h8cVar), l8c.u0(l8c.h6, h8cVar));
                wh1Var.e.b(f);
                wh1Var.f.setTextColor(f);
                return;
        }
    }
}
