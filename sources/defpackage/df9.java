package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class df9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hg9 b;

    public df9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                hg9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg9Var.u0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg9Var.U = floatValue;
                hg9Var.S.setAlpha(floatValue);
                hg9Var.S.setScaleX(hm.R1(0.6f, 1.0f, floatValue));
                hg9Var.S.setScaleY(hm.R1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = hg9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) hg9Var.S.getLayoutParams();
                layoutParams.rightMargin = hm.U1(floatValue, -hg9Var.S.getMeasuredWidth(), hm.L(-4.0f));
                hg9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
