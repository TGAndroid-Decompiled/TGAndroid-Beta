package defpackage;

import android.animation.ValueAnimator;
public final class vpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wpc b;

    public vpc(wpc wpcVar, byte b) {
        this.a = b;
        this.b = wpcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wpc wpcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.d = intValue;
                wpcVar.e = intValue;
                wpcVar.f = intValue;
                wpcVar.h = intValue;
                wpcVar.n = intValue;
                wpcVar.invalidate();
                return;
            default:
                wpcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpcVar.d = hm.U1(floatValue, wpcVar.G, hm.L(56.0f));
                wpcVar.e = hm.U1(floatValue, wpcVar.G, hm.L(36.0f));
                wpcVar.f = hm.U1(floatValue, wpcVar.G, hm.L(60.0f));
                wpcVar.h = hm.U1(floatValue, wpcVar.G, hm.L(36.0f));
                wpcVar.n = hm.U1(floatValue, wpcVar.G, hm.L(64.0f));
                wpcVar.r = hm.U1(floatValue, 0, hm.L(50.0f));
                wpcVar.s = hm.U1(floatValue, 0, hm.L(20.0f));
                wpcVar.w = hm.U1(floatValue, 0, 0);
                wpcVar.x = hm.U1(floatValue, 0, hm.L(-20.0f));
                wpcVar.y = hm.U1(floatValue, 0, hm.L(-40.0f));
                wpcVar.invalidate();
                return;
        }
    }
}
