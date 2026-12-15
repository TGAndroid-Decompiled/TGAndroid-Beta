package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class l4b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p4b b;

    public l4b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.d(p4bVar.c0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = o40.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                p4bVar.B0 = y;
                FrameLayout frameLayout = p4bVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(p4bVar.B0);
                p4bVar.invalidate();
                return;
            default:
                p4bVar.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p4bVar.d(p4bVar.c0);
                return;
        }
    }
}
