package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class ct8 extends bi9 {
    public final t75 f3;
    public long g3;
    public final it8 h3;

    public ct8(it8 it8Var, Context context) {
        super(context, null);
        this.h3 = it8Var;
        this.f3 = new t75(8);
    }

    @Override
    public final boolean L0(float f) {
        if (f >= this.h3.u1 + bm.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        it8 it8Var = this.h3;
        if (it8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            it8Var.z1 = ho4.A((float) abs, it8Var.A1, 1800.0f, it8Var.z1);
            while (true) {
                f = it8Var.z1;
                float f2 = it8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                it8Var.z1 = f - f2;
            }
            it8Var.y1.setTranslate(f, 0.0f);
            it8Var.x1.setLocalMatrix(it8Var.y1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        t75 t75Var = this.f3;
        t75Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        t75Var.b(p0c.u0(p0c.c5, this.o2));
        t75Var.draw(canvas);
    }
}
