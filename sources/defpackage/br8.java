package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class br8 extends kf9 {
    public final z85 i3;
    public long j3;
    public final ir8 k3;

    public br8(ir8 ir8Var, Context context) {
        super(context, null);
        this.k3 = ir8Var;
        this.i3 = new z85(8);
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
        ir8 ir8Var = this.k3;
        if (ir8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            ir8Var.C1 = ss6.d((float) abs, ir8Var.D1, 1800.0f, ir8Var.C1);
            while (true) {
                f = ir8Var.C1;
                float f2 = ir8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                }
                ir8Var.C1 = f - f2;
            }
            ir8Var.B1.setTranslate(f, 0.0f);
            ir8Var.A1.setLocalMatrix(ir8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - nm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        z85 z85Var = this.i3;
        z85Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        z85Var.b(aje.u0(aje.c5, this.r2));
        z85Var.draw(canvas);
    }
}
