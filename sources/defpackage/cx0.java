package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class cx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fy0 b;
    public final int c;
    public final int d;

    public cx0(fy0 fy0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = fy0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = fy0Var.R;
                paint.setColor(hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                fy0Var.F();
                fy0Var.f.invalidate();
                zw zwVar = fy0Var.Z0;
                if (zwVar != null) {
                    if (bm.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zwVar.b(z, false);
                    fy0Var.Z0.setBackgroundColor(paint.getColor());
                }
                fy0Var.K();
                return;
            default:
                fy0Var.T = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                fy0Var.h();
                return;
        }
    }
}
