package defpackage;

import android.animation.ValueAnimator;
public final class ujf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vjf b;

    public ujf(vjf vjfVar, byte b) {
        this.a = b;
        this.b = vjfVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vjf vjfVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vjfVar.d = intValue;
                vjfVar.e = intValue;
                vjfVar.f = intValue;
                vjfVar.h = intValue;
                vjfVar.n = intValue;
                vjfVar.invalidate();
                return;
            default:
                vjfVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vjfVar.d = nm.Y1(floatValue, vjfVar.J, nm.M(56.0f));
                vjfVar.e = nm.Y1(floatValue, vjfVar.J, nm.M(36.0f));
                vjfVar.f = nm.Y1(floatValue, vjfVar.J, nm.M(60.0f));
                vjfVar.h = nm.Y1(floatValue, vjfVar.J, nm.M(36.0f));
                vjfVar.n = nm.Y1(floatValue, vjfVar.J, nm.M(64.0f));
                vjfVar.r = nm.Y1(floatValue, 0, nm.M(50.0f));
                vjfVar.s = nm.Y1(floatValue, 0, nm.M(20.0f));
                vjfVar.w = nm.Y1(floatValue, 0, 0);
                vjfVar.x = nm.Y1(floatValue, 0, nm.M(-20.0f));
                vjfVar.y = nm.Y1(floatValue, 0, nm.M(-40.0f));
                vjfVar.invalidate();
                return;
        }
    }
}
