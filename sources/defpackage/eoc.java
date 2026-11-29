package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class eoc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hoc b;

    public eoc(hoc hocVar, byte b) {
        this.a = b;
        this.b = hocVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hoc hocVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = hocVar.d;
                layoutParams.x = (int) floatValue;
                hm.N3(hocVar.c, hocVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = hocVar.d;
                layoutParams2.y = (int) floatValue2;
                hm.N3(hocVar.c, hocVar.a, layoutParams2);
                return;
        }
    }
}
