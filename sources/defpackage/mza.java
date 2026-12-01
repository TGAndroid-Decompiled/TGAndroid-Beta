package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class mza implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pza b;

    public mza(pza pzaVar, byte b) {
        this.a = b;
        this.b = pzaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pza pzaVar = this.b;
        switch (b) {
            case 0:
                pzaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pzaVar.d(pzaVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = m00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                pzaVar.A0 = x;
                FrameLayout frameLayout = pzaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(pzaVar.A0);
                pzaVar.invalidate();
                return;
            default:
                pzaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pzaVar.d(pzaVar.b0);
                return;
        }
    }
}
