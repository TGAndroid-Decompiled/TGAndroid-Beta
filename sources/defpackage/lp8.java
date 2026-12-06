package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class lp8 extends ce9 {
    public final m55 g3;
    public long h3;
    public final rp8 i3;

    public lp8(rp8 rp8Var, Context context) {
        super(context, null);
        this.i3 = rp8Var;
        this.g3 = new m55(8);
    }

    @Override
    public final boolean J0(float f) {
        if (f >= this.i3.u1 + ul.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        rp8 rp8Var = this.i3;
        if (rp8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            rp8Var.z1 = ez6.d((float) abs, rp8Var.A1, 1800.0f, rp8Var.z1);
            while (true) {
                f = rp8Var.z1;
                float f2 = rp8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                rp8Var.z1 = f - f2;
            }
            rp8Var.y1.setTranslate(f, 0.0f);
            rp8Var.x1.setLocalMatrix(rp8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - ul.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        m55 m55Var = this.g3;
        m55Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        m55Var.b(svb.w0(svb.i5, this.o2));
        m55Var.draw(canvas);
    }
}
