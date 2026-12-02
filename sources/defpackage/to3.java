package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class to3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cp3 b;

    public to3(cp3 cp3Var, byte b) {
        this.a = b;
        this.b = cp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cp3 cp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = cp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.x2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cp3Var.c0 = floatValue2;
                cp3Var.f.e(floatValue2);
                return;
            default:
                cp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tu1 tu1Var = cp3Var.F0;
                if (tu1Var != null && !tu1Var.e0()) {
                    cp3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
