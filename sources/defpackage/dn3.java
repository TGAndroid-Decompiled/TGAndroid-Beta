package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class dn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ln3 b;

    public dn3(ln3 ln3Var, byte b) {
        this.a = b;
        this.b = ln3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                d dVar = ln3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.x2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln3Var.c0 = floatValue2;
                ln3Var.f.e(floatValue2);
                return;
            default:
                ln3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut1 ut1Var = ln3Var.F0;
                if (ut1Var != null && !ut1Var.e0()) {
                    ln3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
