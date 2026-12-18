package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
public final class fs3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ns3 b;

    public fs3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                e eVar = ns3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.y2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ns3Var.f0 = floatValue2;
                ns3Var.f.e(floatValue2);
                return;
            default:
                ns3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rv1 rv1Var = ns3Var.I0;
                if (rv1Var != null && !rv1Var.g0()) {
                    ns3Var.I0.e0();
                    return;
                }
                return;
        }
    }
}
