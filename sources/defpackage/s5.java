package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class s5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a b;

    public s5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t6 t6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                jj9 jj9Var = aVar.i1;
                if (jj9Var != null) {
                    jj9Var.run();
                    return;
                }
                return;
            case 1:
                jj9 jj9Var2 = aVar.i1;
                if (jj9Var2 != null) {
                    jj9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = pm.M(23.0f);
                    float Y1 = pm.Y1(aVar.s0, pm.M(18.33f), pm.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (t6Var = aVar.I) != null) {
                    t6Var.setTranslationX(-pm.V1(pm.M(10.0f), pm.M(5.0f), aVar.s0));
                }
                jj9 jj9Var3 = aVar.i1;
                if (jj9Var3 != null) {
                    jj9Var3.run();
                    return;
                }
                return;
            case 3:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.o();
                return;
            default:
                aVar.J1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.o();
                return;
        }
    }
}
