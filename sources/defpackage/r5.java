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
                ov9 ov9Var = aVar.i1;
                if (ov9Var != null) {
                    ov9Var.run();
                    return;
                }
                return;
            case 1:
                ov9 ov9Var2 = aVar.i1;
                if (ov9Var2 != null) {
                    ov9Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.s0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.V0) {
                    float M = cn.M(23.0f);
                    float Y1 = cn.Y1(aVar.s0, cn.M(18.33f), cn.M(23.0f));
                    aVar.a.t(Y1, M, M, Y1);
                    aVar.invalidate();
                }
                if (aVar.T0 && (s6Var = aVar.I) != null) {
                    s6Var.setTranslationX(-cn.V1(cn.M(10.0f), cn.M(5.0f), aVar.s0));
                }
                ov9 ov9Var3 = aVar.i1;
                if (ov9Var3 != null) {
                    ov9Var3.run();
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
