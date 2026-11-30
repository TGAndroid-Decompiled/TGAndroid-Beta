package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class te9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xf9 b;

    public te9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                xf9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf9Var.s0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf9Var.U = floatValue;
                xf9Var.S.setAlpha(floatValue);
                xf9Var.S.setScaleX(gl.S1(0.6f, 1.0f, floatValue));
                xf9Var.S.setScaleY(gl.S1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = xf9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xf9Var.S.getLayoutParams();
                layoutParams.rightMargin = gl.V1(floatValue, -xf9Var.S.getMeasuredWidth(), gl.M(-4.0f));
                xf9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
