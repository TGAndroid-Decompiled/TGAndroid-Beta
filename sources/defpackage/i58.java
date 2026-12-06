package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class i58 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final v58 b;

    public i58(v58 v58Var, byte b) {
        this.a = b;
        this.b = v58Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v58Var.b0 = floatValue;
                v58Var.h(floatValue);
                v58Var.setAlpha(v58Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = v58Var.e;
                b6Var.setScaleX(ul.T1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(ul.T1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(ul.T1(0.0f, 1.0f, floatValue2));
                TextView textView = v58Var.x;
                textView.setScaleX(ul.T1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(ul.T1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(ul.T1(1.0f, 0.0f, floatValue2));
                v58Var.s.setAlpha(ul.T1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
