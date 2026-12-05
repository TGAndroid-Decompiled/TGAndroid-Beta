package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class ssc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vsc b;

    public ssc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = vscVar.d;
                layoutParams.x = (int) floatValue;
                pl.P3(vscVar.c, vscVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = vscVar.d;
                layoutParams2.y = (int) floatValue2;
                pl.P3(vscVar.c, vscVar.a, layoutParams2);
                return;
        }
    }
}
