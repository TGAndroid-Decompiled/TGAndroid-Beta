package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class f78 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final q78 b;

    public f78(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q78Var.b0 = floatValue;
                q78Var.h(floatValue);
                q78Var.setAlpha(q78Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = q78Var.e;
                b6Var.setScaleX(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(bm.U1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                TextView textView = q78Var.x;
                textView.setScaleX(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(bm.U1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(bm.U1(1.0f, 0.0f, floatValue2));
                q78Var.s.setAlpha(bm.U1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
