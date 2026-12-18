package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class dy8 extends bn9 {
    public final zb5 j3;
    public long k3;
    public final jy8 l3;

    public dy8(jy8 jy8Var, Context context) {
        super(context, null);
        this.l3 = jy8Var;
        this.j3 = new zb5(8);
    }

    @Override
    public final boolean K0(float f) {
        if (f >= this.l3.x1 + cm.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        jy8 jy8Var = this.l3;
        if (jy8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.k3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.k3 = elapsedRealtime;
            jy8Var.C1 = ny6.b((float) abs, jy8Var.D1, 1800.0f, jy8Var.C1);
            while (true) {
                f = jy8Var.C1;
                float f2 = jy8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                }
                jy8Var.C1 = f - f2;
            }
            jy8Var.B1.setTranslate(f, 0.0f);
            jy8Var.A1.setLocalMatrix(jy8Var.B1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - cm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        zb5 zb5Var = this.j3;
        zb5Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        zb5Var.b(j6c.u0(j6c.c5, this.r2));
        zb5Var.draw(canvas);
    }
}
