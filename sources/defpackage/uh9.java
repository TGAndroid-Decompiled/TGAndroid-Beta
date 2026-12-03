package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class uh9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yi9 b;

    public uh9(yi9 yi9Var, byte b) {
        this.a = b;
        this.b = yi9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                yi9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi9Var.u0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi9Var.U = floatValue;
                yi9Var.S.setAlpha(floatValue);
                yi9Var.S.setScaleX(pl.T1(0.6f, 1.0f, floatValue));
                yi9Var.S.setScaleY(pl.T1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = yi9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) yi9Var.S.getLayoutParams();
                layoutParams.rightMargin = pl.W1(floatValue, -yi9Var.S.getMeasuredWidth(), pl.M(-4.0f));
                yi9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
