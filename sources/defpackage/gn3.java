package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class gn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final on3 b;

    public gn3(on3 on3Var, byte b) {
        this.a = b;
        this.b = on3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                d dVar = on3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.x2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on3Var.c0 = floatValue2;
                on3Var.f.e(floatValue2);
                return;
            default:
                on3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut1 ut1Var = on3Var.F0;
                if (ut1Var != null && !ut1Var.e0()) {
                    on3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
