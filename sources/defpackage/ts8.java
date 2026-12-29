package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class ts8 extends ch9 {
    public final a95 i3;
    public long j3;
    public final at8 k3;

    public ts8(at8 at8Var, Context context) {
        super(context, null);
        this.k3 = at8Var;
        this.i3 = new a95(8);
    }

    @Override
    public final boolean L0(float f) {
        if (f >= this.k3.x1 + nm.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        at8 at8Var = this.k3;
        if (at8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            at8Var.C1 = zt6.d((float) abs, at8Var.D1, 1800.0f, at8Var.C1);
            while (true) {
                f = at8Var.C1;
                float f2 = at8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                }
                at8Var.C1 = f - f2;
            }
            at8Var.B1.setTranslate(f, 0.0f);
            at8Var.A1.setLocalMatrix(at8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - nm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        a95 a95Var = this.i3;
        a95Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        a95Var.b(yle.u0(yle.c5, this.r2));
        a95Var.draw(canvas);
    }
}
