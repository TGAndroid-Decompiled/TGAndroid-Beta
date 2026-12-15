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
                iv9 iv9Var = aVar.f1;
                if (iv9Var != null) {
                    iv9Var.run();
                    return;
                }
                return;
            case 1:
                iv9 iv9Var2 = aVar.f1;
                if (iv9Var2 != null) {
                    iv9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = bm.M(23.0f);
                    float X1 = bm.X1(aVar.p0, bm.M(18.33f), bm.M(23.0f));
                    aVar.a.t(X1, M, M, X1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (s6Var = aVar.F) != null) {
                    s6Var.setTranslationX(-bm.U1(bm.M(10.0f), bm.M(5.0f), aVar.p0));
                }
                iv9 iv9Var3 = aVar.f1;
                if (iv9Var3 != null) {
                    iv9Var3.run();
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
