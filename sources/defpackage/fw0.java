package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
public final class fw0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ix0 b;
    public final int c;
    public final int d;

    public fw0(ix0 ix0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ix0Var;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ix0Var.R;
                paint.setColor(yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ix0Var.F();
                ix0Var.f.invalidate();
                bw bwVar = ix0Var.Z0;
                if (bwVar != null) {
                    if (gl.B(paint.getColor()) <= 0.721f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bwVar.b(z, false);
                    ix0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ix0Var.K();
                return;
            default:
                ix0Var.T = yn2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ix0Var.i();
                return;
        }
    }
}
