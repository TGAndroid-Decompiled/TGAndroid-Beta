package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class fn8 extends tb9 {
    public final d45 f3;
    public long g3;
    public final ln8 h3;

    public fn8(ln8 ln8Var, Context context) {
        super(context, null);
        this.h3 = ln8Var;
        this.f3 = new d45(8);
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
        ln8 ln8Var = this.h3;
        if (ln8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            ln8Var.z1 = sw6.d((float) abs, ln8Var.A1, 1800.0f, ln8Var.z1);
            while (true) {
                f = ln8Var.z1;
                float f2 = ln8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                ln8Var.z1 = f - f2;
            }
            ln8Var.y1.setTranslate(f, 0.0f);
            ln8Var.x1.setLocalMatrix(ln8Var.y1);
            l1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - gl.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        d45 d45Var = this.f3;
        d45Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        d45Var.b(ctb.v0(ctb.i5, this.o2));
        d45Var.draw(canvas);
    }
}
