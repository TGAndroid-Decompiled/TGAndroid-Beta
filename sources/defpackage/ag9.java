package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class ag9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eh9 b;

    public ag9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                eh9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eh9Var.t0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eh9Var.U = floatValue;
                eh9Var.S.setAlpha(floatValue);
                eh9Var.S.setScaleX(hl.S1(0.6f, 1.0f, floatValue));
                eh9Var.S.setScaleY(hl.S1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = eh9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) eh9Var.S.getLayoutParams();
                layoutParams.rightMargin = hl.V1(floatValue, -eh9Var.S.getMeasuredWidth(), hl.M(-4.0f));
                eh9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
