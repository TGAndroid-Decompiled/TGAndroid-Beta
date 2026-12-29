package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class kx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ny0 b;
    public final int c;
    public final int d;

    public kx0(ny0 ny0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ny0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ny0Var.U;
                paint.setColor(so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ny0Var.F();
                ny0Var.f.invalidate();
                lx lxVar = ny0Var.c1;
                if (lxVar != null) {
                    if (nm.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lxVar.b(z, false);
                    ny0Var.c1.setBackgroundColor(paint.getColor());
                }
                ny0Var.K();
                return;
            default:
                ny0Var.W = so2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ny0Var.h();
                return;
        }
    }
}
