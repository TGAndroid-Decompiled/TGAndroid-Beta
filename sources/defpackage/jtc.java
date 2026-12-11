package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class jtc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mtc b;

    public jtc(mtc mtcVar, byte b) {
        this.a = b;
        this.b = mtcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mtc mtcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = mtcVar.d;
                layoutParams.x = (int) floatValue;
                am.Q3(mtcVar.c, mtcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = mtcVar.d;
                layoutParams2.y = (int) floatValue2;
                am.Q3(mtcVar.c, mtcVar.a, layoutParams2);
                return;
        }
    }
}
