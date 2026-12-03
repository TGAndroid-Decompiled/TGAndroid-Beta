package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class uo3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dp3 b;

    public uo3(dp3 dp3Var, byte b) {
        this.a = b;
        this.b = dp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dp3 dp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = dp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.w2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dp3Var.c0 = floatValue2;
                dp3Var.f.e(floatValue2);
                return;
            default:
                dp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu1 uu1Var = dp3Var.F0;
                if (uu1Var != null && !uu1Var.e0()) {
                    dp3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
