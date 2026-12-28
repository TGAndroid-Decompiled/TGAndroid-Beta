package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
public final class eq3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mq3 b;

    public eq3(mq3 mq3Var, byte b) {
        this.a = b;
        this.b = mq3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mq3 mq3Var = this.b;
        switch (b) {
            case 0:
                e eVar = mq3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mq3Var.f0 = floatValue2;
                mq3Var.f.e(floatValue2);
                return;
            default:
                mq3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tu1 tu1Var = mq3Var.I0;
                if (tu1Var != null && !tu1Var.g0()) {
                    mq3Var.I0.e0();
                    return;
                }
                return;
        }
    }
}
