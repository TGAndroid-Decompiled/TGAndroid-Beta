package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class auf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final duf b;

    public auf(duf dufVar, byte b) {
        this.a = b;
        this.b = dufVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        duf dufVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = dufVar.d;
                layoutParams.x = (int) floatValue;
                pm.S3(dufVar.c, dufVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = dufVar.d;
                layoutParams2.y = (int) floatValue2;
                pm.S3(dufVar.c, dufVar.a, layoutParams2);
                return;
        }
    }
}
