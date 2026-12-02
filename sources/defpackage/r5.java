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
                ua9 ua9Var = aVar.f1;
                if (ua9Var != null) {
                    ua9Var.run();
                    return;
                }
                return;
            case 1:
                ua9 ua9Var2 = aVar.f1;
                if (ua9Var2 != null) {
                    ua9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = ol.M(23.0f);
                    float V1 = ol.V1(aVar.p0, ol.M(18.33f), ol.M(23.0f));
                    aVar.a.t(V1, M, M, V1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-ol.S1(ol.M(10.0f), ol.M(5.0f), aVar.p0));
                }
                ua9 ua9Var3 = aVar.f1;
                if (ua9Var3 != null) {
                    ua9Var3.run();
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
