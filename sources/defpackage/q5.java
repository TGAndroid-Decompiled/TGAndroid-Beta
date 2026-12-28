package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class q5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a b;

    public q5(a aVar, byte b) {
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
                vm9 vm9Var = aVar.i1;
                if (vm9Var != null) {
                    vm9Var.run();
                    return;
                }
                return;
            case 1:
                vm9 vm9Var2 = aVar.i1;
                if (vm9Var2 != null) {
                    vm9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = nm.M(23.0f);
                    float Y1 = nm.Y1(aVar.s0, nm.M(18.33f), nm.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (r6Var = aVar.I) != null) {
                    r6Var.setTranslationX(-nm.V1(nm.M(10.0f), nm.M(5.0f), aVar.s0));
                }
                vm9 vm9Var3 = aVar.i1;
                if (vm9Var3 != null) {
                    vm9Var3.run();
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
