package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class cp3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kp3 b;

    public cp3(kp3 kp3Var, byte b) {
        this.a = b;
        this.b = kp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kp3 kp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = kp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.v2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp3Var.c0 = floatValue2;
                kp3Var.f.e(floatValue2);
                return;
            default:
                kp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zu1 zu1Var = kp3Var.F0;
                if (zu1Var != null && !zu1Var.e0()) {
                    kp3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
