package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class v2b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final z2b b;

    public v2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2bVar.d(z2bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = j10.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                z2bVar.B0 = x;
                FrameLayout frameLayout = z2bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(z2bVar.B0);
                z2bVar.invalidate();
                return;
            default:
                z2bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2bVar.d(z2bVar.c0);
                return;
        }
    }
}
