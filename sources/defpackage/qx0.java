package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class qx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ty0 b;
    public final int c;
    public final int d;

    public qx0(ty0 ty0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ty0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ty0Var.U;
                paint.setColor(lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ty0Var.F();
                ty0Var.f.invalidate();
                bx bxVar = ty0Var.c1;
                if (bxVar != null) {
                    if (cm.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bxVar.b(z, false);
                    ty0Var.c1.setBackgroundColor(paint.getColor());
                }
                ty0Var.K();
                return;
            default:
                ty0Var.W = lq2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ty0Var.h();
                return;
        }
    }
}
