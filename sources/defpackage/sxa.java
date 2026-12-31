package defpackage;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
public final class sxa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vxa b;

    public sxa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                vxaVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vxaVar.d(vxaVar.f0);
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float y = c50.y((float) Math.pow((floatValue * 2.0f) - 2.0f, 2.0d), 0.075f, floatValue, 1.0f);
                vxaVar.E0 = y;
                FrameLayout frameLayout = vxaVar.b;
                frameLayout.setScaleX(y);
                frameLayout.setScaleY(vxaVar.E0);
                vxaVar.invalidate();
                return;
            default:
                vxaVar.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vxaVar.d(vxaVar.f0);
                return;
        }
    }
}
