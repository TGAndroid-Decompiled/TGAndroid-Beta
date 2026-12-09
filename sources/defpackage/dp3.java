package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class dp3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lp3 b;

    public dp3(lp3 lp3Var, byte b) {
        this.a = b;
        this.b = lp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lp3 lp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = lp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.v2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lp3Var.c0 = floatValue2;
                lp3Var.f.e(floatValue2);
                return;
            default:
                lp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1 cv1Var = lp3Var.F0;
                if (cv1Var != null && !cv1Var.e0()) {
                    lp3Var.F0.c0();
                    return;
                }
                return;
        }
    }
}
