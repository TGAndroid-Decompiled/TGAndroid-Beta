package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class f68 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q68 b;

    public f68(q68 q68Var, byte b) {
        this.a = b;
        this.b = q68Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q68 q68Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q68Var.b0 = floatValue;
                q68Var.h(floatValue);
                q68Var.setAlpha(q68Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = q68Var.e;
                b6Var.setScaleX(am.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(am.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(am.U1(0.0f, 1.0f, floatValue2));
                TextView textView = q68Var.x;
                textView.setScaleX(am.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(am.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(am.U1(1.0f, 0.0f, floatValue2));
                q68Var.s.setAlpha(am.U1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
