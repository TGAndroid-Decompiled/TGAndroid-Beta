package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
public final class bh9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fi9 b;

    public bh9(fi9 fi9Var, byte b) {
        this.a = b;
        this.b = fi9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        fi9 fi9Var = this.b;
        switch (b) {
            case 0:
                fi9Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi9Var.t0();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi9Var.U = floatValue;
                fi9Var.S.setAlpha(floatValue);
                fi9Var.S.setScaleX(gl.S1(0.6f, 1.0f, floatValue));
                fi9Var.S.setScaleY(gl.S1(0.6f, 1.0f, floatValue));
                FrameLayout frameLayout = fi9Var.S;
                if (floatValue > 0.0f) {
                    i = 0;
                } else {
                    i = 4;
                }
                frameLayout.setVisibility(i);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fi9Var.S.getLayoutParams();
                layoutParams.rightMargin = gl.V1(floatValue, -fi9Var.S.getMeasuredWidth(), gl.M(-4.0f));
                fi9Var.S.setLayoutParams(layoutParams);
                return;
        }
    }
}
