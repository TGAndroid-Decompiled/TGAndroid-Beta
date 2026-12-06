package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class lj9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pk9 b;

    public lj9(pk9 pk9Var, byte b) {
        this.a = b;
        this.b = pk9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                pk9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pk9Var.u0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pk9Var.U = floatValue;
                pk9Var.S.setAlpha(floatValue);
                pk9Var.S.setScaleX(ul.T1(0.6f, 1.0f, floatValue));
                pk9Var.S.setScaleY(ul.T1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = pk9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) pk9Var.S.getLayoutParams();
                layoutParams.rightMargin = ul.W1(floatValue, -pk9Var.S.getMeasuredWidth(), ul.M(-4.0f));
                pk9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
