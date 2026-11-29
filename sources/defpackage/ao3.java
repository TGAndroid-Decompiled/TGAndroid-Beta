package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class ao3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final io3 b;

    public ao3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                d dVar = io3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.B2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io3Var.c0 = floatValue2;
                io3Var.f.e(floatValue2);
                return;
            default:
                io3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ru1 ru1Var = io3Var.F0;
                if (ru1Var != null && !ru1Var.e0()) {
                    io3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
