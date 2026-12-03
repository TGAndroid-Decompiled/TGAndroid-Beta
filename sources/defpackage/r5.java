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
        r6 r6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                n99 n99Var = aVar.f1;
                if (n99Var != null) {
                    n99Var.run();
                    return;
                }
                return;
            case 1:
                n99 n99Var2 = aVar.f1;
                if (n99Var2 != null) {
                    n99Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = pl.M(23.0f);
                    float W1 = pl.W1(aVar.p0, pl.M(18.33f), pl.M(23.0f));
                    aVar.a.t(W1, M, M, W1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-pl.T1(pl.M(10.0f), pl.M(5.0f), aVar.p0));
                }
                n99 n99Var3 = aVar.f1;
                if (n99Var3 != null) {
                    n99Var3.run();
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
