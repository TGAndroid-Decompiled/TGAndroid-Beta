package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class tnc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wnc b;

    public tnc(wnc wncVar, byte b) {
        this.a = b;
        this.b = wncVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wnc wncVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = wncVar.d;
                layoutParams.x = (int) floatValue;
                gl.O3(wncVar.c, wncVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = wncVar.d;
                layoutParams2.y = (int) floatValue2;
                gl.O3(wncVar.c, wncVar.a, layoutParams2);
                return;
        }
    }
}
