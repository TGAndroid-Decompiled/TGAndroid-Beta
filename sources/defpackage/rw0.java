package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class rw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ux0 b;
    public final int c;
    public final int d;

    public rw0(ux0 ux0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ux0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ux0Var.R;
                paint.setColor(lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ux0Var.F();
                ux0Var.f.invalidate();
                ow owVar = ux0Var.Z0;
                if (owVar != null) {
                    if (ol.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    owVar.b(z, false);
                    ux0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ux0Var.K();
                return;
            default:
                ux0Var.T = lo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ux0Var.i();
                return;
        }
    }
}
