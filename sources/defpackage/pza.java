package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class pza implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sza b;

    public pza(sza szaVar, byte b) {
        this.a = b;
        this.b = szaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sza szaVar = this.b;
        switch (b) {
            case 0:
                szaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                szaVar.d(szaVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = m00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                szaVar.A0 = x;
                FrameLayout frameLayout = szaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(szaVar.A0);
                szaVar.invalidate();
                return;
            default:
                szaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                szaVar.d(szaVar.b0);
                return;
        }
    }
}
