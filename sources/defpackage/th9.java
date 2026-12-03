package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class th9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xi9 b;

    public th9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                xi9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi9Var.u0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi9Var.U = floatValue;
                xi9Var.S.setAlpha(floatValue);
                xi9Var.S.setScaleX(ol.S1(0.6f, 1.0f, floatValue));
                xi9Var.S.setScaleY(ol.S1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = xi9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xi9Var.S.getLayoutParams();
                layoutParams.rightMargin = ol.V1(floatValue, -xi9Var.S.getMeasuredWidth(), ol.M(-4.0f));
                xi9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
