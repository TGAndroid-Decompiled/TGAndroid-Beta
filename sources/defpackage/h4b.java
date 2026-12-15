package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class h4b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l4b b;

    public h4b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                l4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4bVar.d(l4bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                l4bVar.B0 = y;
                FrameLayout frameLayout = l4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(l4bVar.B0);
                l4bVar.invalidate();
                return;
            default:
                l4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4bVar.d(l4bVar.c0);
                return;
        }
    }
}
