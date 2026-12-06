package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class r5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a b;

    public r5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        s6 s6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                u79 u79Var = aVar.f1;
                if (u79Var != null) {
                    u79Var.run();
                    return;
                }
                return;
            case 1:
                u79 u79Var2 = aVar.f1;
                if (u79Var2 != null) {
                    u79Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = ul.M(23.0f);
                    float W1 = ul.W1(aVar.p0, ul.M(18.33f), ul.M(23.0f));
                    aVar.a.t(W1, M, M, W1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (s6Var = aVar.F) != null) {
                    s6Var.setTranslationX(-ul.T1(ul.M(10.0f), ul.M(5.0f), aVar.p0));
                }
                u79 u79Var3 = aVar.f1;
                if (u79Var3 != null) {
                    u79Var3.run();
                    return;
                }
                return;
            case 3:
                aVar.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                return;
            default:
                aVar.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                return;
        }
    }
}
