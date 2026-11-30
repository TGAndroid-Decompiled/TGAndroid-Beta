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
                j99 j99Var = aVar.f1;
                if (j99Var != null) {
                    j99Var.run();
                    return;
                }
                return;
            case 1:
                j99 j99Var2 = aVar.f1;
                if (j99Var2 != null) {
                    j99Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = hl.M(23.0f);
                    float V1 = hl.V1(aVar.p0, hl.M(18.33f), hl.M(23.0f));
                    aVar.a.t(V1, M, M, V1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-hl.S1(hl.M(10.0f), hl.M(5.0f), aVar.p0));
                }
                j99 j99Var3 = aVar.f1;
                if (j99Var3 != null) {
                    j99Var3.run();
                    return;
                }
                return;
            case 3:
                aVar.F1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.j();
                return;
            default:
                aVar.F1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.j();
                return;
        }
    }
}
