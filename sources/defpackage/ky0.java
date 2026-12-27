package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class ky0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nz0 b;
    public final int c;
    public final int d;

    public ky0(nz0 nz0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = nz0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = nz0Var.U;
                paint.setColor(gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                nz0Var.F();
                nz0Var.f.invalidate();
                zx zxVar = nz0Var.c1;
                if (zxVar != null) {
                    if (an.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zxVar.b(z, false);
                    nz0Var.c1.setBackgroundColor(paint.getColor());
                }
                nz0Var.K();
                return;
            default:
                nz0Var.W = gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                nz0Var.h();
                return;
        }
    }
}
