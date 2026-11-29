package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class lxa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oxa b;

    public lxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                oxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxaVar.d(oxaVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = b10.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                oxaVar.A0 = x;
                FrameLayout frameLayout = oxaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(oxaVar.A0);
                oxaVar.invalidate();
                return;
            default:
                oxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oxaVar.d(oxaVar.b0);
                return;
        }
    }
}
