package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
public final class po3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xo3 b;

    public po3(xo3 xo3Var, byte b) {
        this.a = b;
        this.b = xo3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xo3 xo3Var = this.b;
        switch (b) {
            case 0:
                e eVar = xo3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.F2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo3Var.f0 = floatValue2;
                xo3Var.f.e(floatValue2);
                return;
            default:
                xo3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wt1 wt1Var = xo3Var.I0;
                if (wt1Var != null && !wt1Var.g0()) {
                    xo3Var.I0.e0();
                    return;
                }
                return;
        }
    }
}
