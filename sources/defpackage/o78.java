package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class o78 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a88 b;

    public o78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a88Var.e0 = floatValue;
                a88Var.h(floatValue);
                a88Var.setAlpha(a88Var.e0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a6 a6Var = a88Var.e;
                a6Var.setScaleX(nm.V1(0.8f, 1.0f, floatValue2));
                a6Var.setScaleY(nm.V1(0.8f, 1.0f, floatValue2));
                a6Var.setAlpha(nm.V1(0.0f, 1.0f, floatValue2));
                TextView textView = a88Var.x;
                textView.setScaleX(nm.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(nm.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(nm.V1(1.0f, 0.0f, floatValue2));
                a88Var.s.setAlpha(nm.V1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
