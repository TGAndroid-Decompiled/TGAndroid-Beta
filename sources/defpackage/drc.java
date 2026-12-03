package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class drc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final grc b;

    public drc(grc grcVar, byte b) {
        this.a = b;
        this.b = grcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        grc grcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = grcVar.d;
                layoutParams.x = (int) floatValue;
                ol.O3(grcVar.c, grcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = grcVar.d;
                layoutParams2.y = (int) floatValue2;
                ol.O3(grcVar.c, grcVar.a, layoutParams2);
                return;
        }
    }
}
