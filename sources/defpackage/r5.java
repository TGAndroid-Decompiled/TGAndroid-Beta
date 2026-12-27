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
                ay9 ay9Var = aVar.i1;
                if (ay9Var != null) {
                    ay9Var.run();
                    return;
                }
                return;
            case 1:
                ay9 ay9Var2 = aVar.i1;
                if (ay9Var2 != null) {
                    ay9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = an.M(23.0f);
                    float Y1 = an.Y1(aVar.s0, an.M(18.33f), an.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (s6Var = aVar.I) != null) {
                    s6Var.setTranslationX(-an.V1(an.M(10.0f), an.M(5.0f), aVar.s0));
                }
                ay9 ay9Var3 = aVar.i1;
                if (ay9Var3 != null) {
                    ay9Var3.run();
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
