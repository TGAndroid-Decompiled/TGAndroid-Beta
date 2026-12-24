package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class qz8 extends uo9 {
    public final id5 i3;
    public long j3;
    public final wz8 k3;

    public qz8(wz8 wz8Var, Context context) {
        super(context, null);
        this.k3 = wz8Var;
        this.i3 = new id5(8);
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
        wz8 wz8Var = this.k3;
        if (wz8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            wz8Var.C1 = yz6.b((float) abs, wz8Var.D1, 1800.0f, wz8Var.C1);
            while (true) {
                f = wz8Var.C1;
                float f2 = wz8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                }
                wz8Var.C1 = f - f2;
            }
            wz8Var.B1.setTranslate(f, 0.0f);
            wz8Var.A1.setLocalMatrix(wz8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - cn.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        id5 id5Var = this.i3;
        id5Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        id5Var.b(l8c.u0(l8c.c5, this.r2));
        id5Var.draw(canvas);
    }
}
