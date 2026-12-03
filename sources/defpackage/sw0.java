package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class sw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vx0 b;
    public final int c;
    public final int d;

    public sw0(vx0 vx0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = vx0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = vx0Var.R;
                paint.setColor(mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                vx0Var.F();
                vx0Var.f.invalidate();
                pw pwVar = vx0Var.Z0;
                if (pwVar != null) {
                    if (pl.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pwVar.b(z, false);
                    vx0Var.Z0.setBackgroundColor(paint.getColor());
                }
                vx0Var.K();
                return;
            default:
                vx0Var.T = mo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                vx0Var.i();
                return;
        }
    }
}
