package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class up3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cq3 b;

    public up3(cq3 cq3Var, byte b) {
        this.a = b;
        this.b = cq3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cq3 cq3Var = this.b;
        switch (b) {
            case 0:
                d dVar = cq3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.w2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cq3Var.c0 = floatValue2;
                cq3Var.f.e(floatValue2);
                return;
            default:
                cq3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ru1 ru1Var = cq3Var.F0;
                if (ru1Var != null && !ru1Var.g0()) {
                    cq3Var.F0.e0();
                    return;
                }
                return;
        }
    }
}
