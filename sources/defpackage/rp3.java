package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;
public final class rp3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zp3 b;

    public rp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                d dVar = zp3Var.f;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = dVar.a;
                chatActivityEnterView.A1 = floatValue;
                chatActivityEnterView.v2();
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp3Var.c0 = floatValue2;
                zp3Var.f.e(floatValue2);
                return;
            default:
                zp3Var.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu1 yu1Var = zp3Var.F0;
                if (yu1Var != null && !yu1Var.f0()) {
                    zp3Var.F0.d0();
                    return;
                }
                return;
        }
    }
}
