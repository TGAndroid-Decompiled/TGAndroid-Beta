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
                gx9 gx9Var = aVar.f1;
                if (gx9Var != null) {
                    gx9Var.run();
                    return;
                }
                return;
            case 1:
                gx9 gx9Var2 = aVar.f1;
                if (gx9Var2 != null) {
                    gx9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = bm.M(23.0f);
                    float Y1 = bm.Y1(aVar.p0, bm.M(18.33f), bm.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (s6Var = aVar.F) != null) {
                    s6Var.setTranslationX(-bm.V1(bm.M(10.0f), bm.M(5.0f), aVar.p0));
                }
                gx9 gx9Var3 = aVar.f1;
                if (gx9Var3 != null) {
                    gx9Var3.run();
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
