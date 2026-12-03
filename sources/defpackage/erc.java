package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class erc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hrc b;

    public erc(hrc hrcVar, byte b) {
        this.a = b;
        this.b = hrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hrc hrcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = hrcVar.d;
                layoutParams.x = (int) floatValue;
                pl.P3(hrcVar.c, hrcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = hrcVar.d;
                layoutParams2.y = (int) floatValue2;
                pl.P3(hrcVar.c, hrcVar.a, layoutParams2);
                return;
        }
    }
}
