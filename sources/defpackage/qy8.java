package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class qy8 extends un9 {
    public final fd5 i3;
    public long j3;
    public final xy8 k3;

    public qy8(xy8 xy8Var, Context context) {
        super(context, null);
        this.k3 = xy8Var;
        this.i3 = new fd5(8);
    }

    @Override
    public final boolean L0(float f) {
        if (f >= this.k3.x1 + cn.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        xy8 xy8Var = this.k3;
        if (xy8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            xy8Var.C1 = jz6.c((float) abs, xy8Var.D1, 1800.0f, xy8Var.C1);
            while (true) {
                f = xy8Var.C1;
                float f2 = xy8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                }
                xy8Var.C1 = f - f2;
            }
            xy8Var.B1.setTranslate(f, 0.0f);
            xy8Var.A1.setLocalMatrix(xy8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - cn.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        fd5 fd5Var = this.i3;
        fd5Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        fd5Var.b(d7c.u0(d7c.c5, this.r2));
        fd5Var.draw(canvas);
    }
}
