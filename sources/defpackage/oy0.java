package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class oy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rz0 b;
    public final int c;
    public final int d;

    public oy0(rz0 rz0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = rz0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = rz0Var.U;
                paint.setColor(mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                rz0Var.F();
                rz0Var.f.invalidate();
                cy cyVar = rz0Var.c1;
                if (cyVar != null) {
                    if (cn.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cyVar.b(z, false);
                    rz0Var.c1.setBackgroundColor(paint.getColor());
                }
                rz0Var.K();
                return;
            default:
                rz0Var.W = mr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                rz0Var.h();
                return;
        }
    }
}
