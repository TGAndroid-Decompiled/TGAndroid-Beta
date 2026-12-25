package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class gdb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jdb b;

    public gdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                jdbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jdbVar.d(jdbVar.f0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = y50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                jdbVar.E0 = y;
                FrameLayout frameLayout = jdbVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(jdbVar.E0);
                jdbVar.invalidate();
                return;
            default:
                jdbVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jdbVar.d(jdbVar.f0);
                return;
        }
    }
}
