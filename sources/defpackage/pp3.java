package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class pp3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xp3 b;

    public pp3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = xp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.v2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xp3Var.c0 = floatValue2;
                xp3Var.f.e(floatValue2);
                return;
            default:
                xp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu1 yu1Var = xp3Var.F0;
                if (yu1Var != null && !yu1Var.f0()) {
                    xp3Var.F0.d0();
                    return;
                }
                return;
        }
    }
}
