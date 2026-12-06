package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class ap3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ip3 b;

    public ap3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                d dVar = ip3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.v2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ip3Var.c0 = floatValue2;
                ip3Var.f.e(floatValue2);
                return;
            default:
                ip3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu1 yu1Var = ip3Var.F0;
                if (yu1Var != null && !yu1Var.e0()) {
                    ip3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
