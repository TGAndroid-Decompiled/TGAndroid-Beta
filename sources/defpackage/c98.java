package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class c98 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n98 b;

    public c98(n98 n98Var, byte b) {
        this.a = b;
        this.b = n98Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n98 n98Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n98Var.b0 = floatValue;
                n98Var.h(floatValue);
                n98Var.setAlpha(n98Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = n98Var.e;
                b6Var.setScaleX(bm.V1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.V1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.V1(0.0f, 1.0f, floatValue2));
                TextView textView = n98Var.x;
                textView.setScaleX(bm.V1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.V1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.V1(1.0f, 0.0f, floatValue2));
                n98Var.s.setAlpha(bm.V1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
