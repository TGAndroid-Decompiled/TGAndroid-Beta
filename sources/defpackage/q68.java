package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class q68 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final b78 b;

    public q68(b78 b78Var, byte b) {
        this.a = b;
        this.b = b78Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b78 b78Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b78Var.b0 = floatValue;
                b78Var.h(floatValue);
                b78Var.setAlpha(b78Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = b78Var.e;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = b78Var.x;
                textView.setScaleX(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, floatValue2));
                b78Var.s.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
