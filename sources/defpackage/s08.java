package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
public final class s08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e18 b;

    public s08(e18 e18Var, byte b) {
        this.a = b;
        this.b = e18Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e18 e18Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e18Var.b0 = floatValue;
                e18Var.h(floatValue);
                e18Var.setAlpha(e18Var.b0);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b6 b6Var = e18Var.e;
                b6Var.setScaleX(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setScaleY(gl.S1(0.8f, 1.0f, floatValue2));
                b6Var.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                TextView textView = e18Var.x;
                textView.setScaleX(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setScaleY(gl.S1(1.0f, 0.9f, floatValue2));
                textView.setAlpha(gl.S1(1.0f, 0.0f, floatValue2));
                e18Var.s.setAlpha(gl.S1(0.0f, 1.0f, floatValue2));
                return;
        }
    }
}
