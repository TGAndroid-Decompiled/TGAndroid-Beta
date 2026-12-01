package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class qza implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tza b;

    public qza(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.d(tzaVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = m00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                tzaVar.A0 = x;
                FrameLayout frameLayout = tzaVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(tzaVar.A0);
                tzaVar.invalidate();
                return;
            default:
                tzaVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tzaVar.d(tzaVar.b0);
                return;
        }
    }
}
