package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
public final class fq3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nq3 b;

    public fq3(nq3 nq3Var, byte b) {
        this.a = b;
        this.b = nq3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nq3 nq3Var = this.b;
        switch (b) {
            case 0:
                e eVar = nq3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nq3Var.f0 = floatValue2;
                nq3Var.f.e(floatValue2);
                return;
            default:
                nq3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu1 uu1Var = nq3Var.I0;
                if (uu1Var != null && !uu1Var.g0()) {
                    nq3Var.I0.e0();
                    return;
                }
                return;
        }
    }
}
