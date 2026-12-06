package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class f2b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final i2b b;

    public f2b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                i2bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i2bVar.d(i2bVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = f10.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                i2bVar.A0 = x;
                FrameLayout frameLayout = i2bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(i2bVar.A0);
                i2bVar.invalidate();
                return;
            default:
                i2bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i2bVar.d(i2bVar.b0);
                return;
        }
    }
}
