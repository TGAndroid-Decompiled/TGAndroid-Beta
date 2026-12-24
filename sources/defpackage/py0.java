package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class py0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sz0 b;
    public final int c;
    public final int d;

    public py0(sz0 sz0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = sz0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = sz0Var.U;
                paint.setColor(or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                sz0Var.F();
                sz0Var.f.invalidate();
                cy cyVar = sz0Var.c1;
                if (cyVar != null) {
                    if (cn.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cyVar.b(z, false);
                    sz0Var.c1.setBackgroundColor(paint.getColor());
                }
                sz0Var.K();
                return;
            default:
                sz0Var.W = or2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                sz0Var.h();
                return;
        }
    }
}
