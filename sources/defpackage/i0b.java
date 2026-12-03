package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class i0b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l0b b;

    public i0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                l0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0bVar.d(l0bVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = z00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                l0bVar.A0 = x;
                FrameLayout frameLayout = l0bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(l0bVar.A0);
                l0bVar.invalidate();
                return;
            default:
                l0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l0bVar.d(l0bVar.b0);
                return;
        }
    }
}
