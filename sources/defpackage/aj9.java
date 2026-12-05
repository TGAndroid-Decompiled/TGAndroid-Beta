package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class aj9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ek9 b;

    public aj9(ek9 ek9Var, byte b) {
        this.a = b;
        this.b = ek9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                ek9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek9Var.u0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek9Var.U = floatValue;
                ek9Var.S.setAlpha(floatValue);
                ek9Var.S.setScaleX(pl.T1(0.6f, 1.0f, floatValue));
                ek9Var.S.setScaleY(pl.T1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = ek9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ek9Var.S.getLayoutParams();
                layoutParams.rightMargin = pl.W1(floatValue, -ek9Var.S.getMeasuredWidth(), pl.M(-4.0f));
                ek9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
