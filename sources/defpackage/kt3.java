package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;
public final class kt3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final st3 b;

    public kt3(st3 st3Var, byte b) {
        this.a = b;
        this.b = st3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        st3 st3Var = this.b;
        switch (b) {
            case 0:
                e eVar = st3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = eVar.a;
                chatActivityEnterView.D1 = floatValue;
                chatActivityEnterView.E2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                st3Var.f0 = floatValue2;
                st3Var.f.e(floatValue2);
                return;
            default:
                st3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nw1 nw1Var = st3Var.I0;
                if (nw1Var != null && !nw1Var.g0()) {
                    st3Var.I0.e0();
                    return;
                }
                return;
        }
    }
}
