package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class ovc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rvc b;

    public ovc(rvc rvcVar, byte b) {
        this.a = b;
        this.b = rvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = rvcVar.d;
                layoutParams.x = (int) floatValue;
                bm.Q3(rvcVar.c, rvcVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = rvcVar.d;
                layoutParams2.y = (int) floatValue2;
                bm.Q3(rvcVar.c, rvcVar.a, layoutParams2);
                return;
        }
    }
}
