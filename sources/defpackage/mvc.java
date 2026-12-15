package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class mvc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pvc b;

    public mvc(pvc pvcVar, byte b) {
        this.a = b;
        this.b = pvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pvc pvcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = pvcVar.d;
                layoutParams.x = (int) floatValue;
                bm.Q3(pvcVar.c, pvcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = pvcVar.d;
                layoutParams2.y = (int) floatValue2;
                bm.Q3(pvcVar.c, pvcVar.a, layoutParams2);
                return;
        }
    }
}
