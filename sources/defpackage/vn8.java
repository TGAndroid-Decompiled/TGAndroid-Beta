package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class vn8 extends mc9 {
    public final x45 f3;
    public long g3;
    public final bo8 h3;

    public vn8(bo8 bo8Var, Context context) {
        super(context, null);
        this.h3 = bo8Var;
        this.f3 = new x45(8);
    }

    @Override
    public final boolean I0(float f) {
        if (f >= this.h3.u1 + ol.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        bo8 bo8Var = this.h3;
        if (bo8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            bo8Var.z1 = ny6.d((float) abs, bo8Var.A1, 1800.0f, bo8Var.z1);
            while (true) {
                f = bo8Var.z1;
                float f2 = bo8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                bo8Var.z1 = f - f2;
            }
            bo8Var.y1.setTranslate(f, 0.0f);
            bo8Var.x1.setLocalMatrix(bo8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - ol.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        x45 x45Var = this.f3;
        x45Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        x45Var.b(xtb.v0(xtb.i5, this.o2));
        x45Var.draw(canvas);
    }
}
