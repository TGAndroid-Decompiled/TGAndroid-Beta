package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class gqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jqc b;

    public gqc(jqc jqcVar, byte b) {
        this.a = b;
        this.b = jqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jqc jqcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = jqcVar.d;
                layoutParams.x = (int) floatValue;
                gl.O3(jqcVar.c, jqcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = jqcVar.d;
                layoutParams2.y = (int) floatValue2;
                gl.O3(jqcVar.c, jqcVar.a, layoutParams2);
                return;
        }
    }
}
