package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class d18 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o18 b;

    public d18(o18 o18Var, byte b) {
        this.a = b;
        this.b = o18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o18 o18Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o18Var.b0 = floatValue;
                o18Var.h(floatValue);
                o18Var.setAlpha(o18Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = o18Var.e;
                b6Var.setScaleX(hm.R1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(hm.R1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(hm.R1(0.0f, 1.0f, floatValue2));
                TextView textView = o18Var.x;
                textView.setScaleX(hm.R1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(hm.R1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(hm.R1(1.0f, 0.0f, floatValue2));
                o18Var.s.setAlpha(hm.R1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
