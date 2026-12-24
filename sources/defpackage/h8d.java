package defpackage;

import android.animation.ValueAnimator;
import android.view.WindowManager;
public final class h8d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k8d b;

    public h8d(k8d k8dVar, byte b) {
        this.a = b;
        this.b = k8dVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k8d k8dVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams = k8dVar.d;
                layoutParams.x = (int) floatValue;
                cn.R3(k8dVar.c, k8dVar.a, layoutParams);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WindowManager.LayoutParams layoutParams2 = k8dVar.d;
                layoutParams2.y = (int) floatValue2;
                cn.R3(k8dVar.c, k8dVar.a, layoutParams2);
                return;
        }
    }
}
