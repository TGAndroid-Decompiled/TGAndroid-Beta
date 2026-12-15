package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class jr8 extends dg9 {
    public final i75 g3;
    public long h3;
    public final pr8 i3;

    public jr8(pr8 pr8Var, Context context) {
        super(context, null);
        this.i3 = pr8Var;
        this.g3 = new i75(8);
    }

    @Override
    public final boolean K0(float f) {
        if (f >= this.i3.u1 + bm.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        pr8 pr8Var = this.i3;
        if (pr8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            pr8Var.z1 = io4.A((float) abs, pr8Var.A1, 1800.0f, pr8Var.z1);
            while (true) {
                f = pr8Var.z1;
                float f2 = pr8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                pr8Var.z1 = f - f2;
            }
            pr8Var.y1.setTranslate(f, 0.0f);
            pr8Var.x1.setLocalMatrix(pr8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        i75 i75Var = this.g3;
        i75Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        i75Var.b(cyb.u0(cyb.c5, this.o2));
        i75Var.draw(canvas);
    }
}
