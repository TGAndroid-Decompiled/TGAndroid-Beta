package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class gn8 extends ub9 {
    public final c45 f3;
    public long g3;
    public final mn8 h3;

    public gn8(mn8 mn8Var, Context context) {
        super(context, null);
        this.h3 = mn8Var;
        this.f3 = new c45(8);
    }

    @Override
    public final boolean I0(float f) {
        if (f >= this.h3.u1 + gl.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        mn8 mn8Var = this.h3;
        if (mn8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            mn8Var.z1 = rw6.d((float) abs, mn8Var.A1, 1800.0f, mn8Var.z1);
            while (true) {
                f = mn8Var.z1;
                float f2 = mn8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                mn8Var.z1 = f - f2;
            }
            mn8Var.y1.setTranslate(f, 0.0f);
            mn8Var.x1.setLocalMatrix(mn8Var.y1);
            l1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - gl.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        c45 c45Var = this.f3;
        c45Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        c45Var.b(etb.v0(etb.i5, this.o2));
        c45Var.draw(canvas);
    }
}
