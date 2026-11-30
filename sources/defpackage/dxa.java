package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class dxa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gxa b;

    public dxa(gxa gxaVar, byte b) {
        this.a = b;
        this.b = gxaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gxa gxaVar = this.b;
        switch (b) {
            case 0:
                gxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxaVar.d(gxaVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = b00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                gxaVar.A0 = x;
                FrameLayout frameLayout = gxaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(gxaVar.A0);
                gxaVar.invalidate();
                return;
            default:
                gxaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gxaVar.d(gxaVar.b0);
                return;
        }
    }
}
