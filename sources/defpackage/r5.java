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
                b59 b59Var = aVar.f1;
                if (b59Var != null) {
                    b59Var.run();
                    return;
                }
                return;
            case 1:
                b59 b59Var2 = aVar.f1;
                if (b59Var2 != null) {
                    b59Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = am.M(23.0f);
                    float X1 = am.X1(aVar.p0, am.M(18.33f), am.M(23.0f));
                    aVar.a.t(X1, M, M, X1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (s6Var = aVar.F) != null) {
                    s6Var.setTranslationX(-am.U1(am.M(10.0f), am.M(5.0f), aVar.p0));
                }
                b59 b59Var3 = aVar.f1;
                if (b59Var3 != null) {
                    b59Var3.run();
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
