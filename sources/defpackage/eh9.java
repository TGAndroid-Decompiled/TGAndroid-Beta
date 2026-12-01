package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class eh9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ii9 b;

    public eh9(ii9 ii9Var, byte b) {
        this.a = b;
        this.b = ii9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                ii9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii9Var.u0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii9Var.U = floatValue;
                ii9Var.S.setAlpha(floatValue);
                ii9Var.S.setScaleX(gl.S1(0.6f, 1.0f, floatValue));
                ii9Var.S.setScaleY(gl.S1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = ii9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ii9Var.S.getLayoutParams();
                layoutParams.rightMargin = gl.V1(floatValue, -ii9Var.S.getMeasuredWidth(), gl.M(-4.0f));
                ii9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
