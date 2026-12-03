package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class s38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final d48 b;

    public s38(d48 d48Var, byte b) {
        this.a = b;
        this.b = d48Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d48 d48Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d48Var.b0 = floatValue;
                d48Var.h(floatValue);
                d48Var.setAlpha(d48Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = d48Var.e;
                b6Var.setScaleX(ol.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(ol.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(ol.S1(0.0f, 1.0f, floatValue2));
                TextView textView = d48Var.x;
                textView.setScaleX(ol.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(ol.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(ol.S1(1.0f, 0.0f, floatValue2));
                d48Var.s.setAlpha(ol.S1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
