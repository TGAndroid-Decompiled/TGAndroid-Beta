package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class c38 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o38 b;

    public c38(o38 o38Var, byte b) {
        this.a = b;
        this.b = o38Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o38 o38Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o38Var.b0 = floatValue;
                o38Var.h(floatValue);
                o38Var.setAlpha(o38Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = o38Var.e;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                TextView textView = o38Var.x;
                textView.setScaleX(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, floatValue2));
                o38Var.s.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
