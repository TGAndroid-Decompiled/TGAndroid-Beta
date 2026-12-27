package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class jf8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vf8 b;

    public jf8(vf8 vf8Var, byte b) {
        this.a = b;
        this.b = vf8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vf8 vf8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf8Var.e0 = floatValue;
                vf8Var.h(floatValue);
                vf8Var.setAlpha(vf8Var.e0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = vf8Var.e;
                b6Var.setScaleX(an.V1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(an.V1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(an.V1(0.0f, 1.0f, floatValue2));
                TextView textView = vf8Var.x;
                textView.setScaleX(an.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(an.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(an.V1(1.0f, 0.0f, floatValue2));
                vf8Var.s.setAlpha(an.V1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
