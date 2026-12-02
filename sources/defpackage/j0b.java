package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class j0b implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final m0b b;

    public j0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m0bVar.d(m0bVar.b0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float x = z00.x((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                m0bVar.A0 = x;
                FrameLayout frameLayout = m0bVar.b;
                frameLayout.setScaleX(x);
                frameLayout.setScaleY(m0bVar.A0);
                m0bVar.invalidate();
                return;
            default:
                m0bVar.z0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m0bVar.d(m0bVar.b0);
                return;
        }
    }
}
