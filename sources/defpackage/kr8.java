package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class kr8 extends eg9 {
    public final j75 g3;
    public long h3;
    public final qr8 i3;

    public kr8(qr8 qr8Var, Context context) {
        super(context, null);
        this.i3 = qr8Var;
        this.g3 = new j75(8);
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
        qr8 qr8Var = this.i3;
        if (qr8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            qr8Var.z1 = jo4.A((float) abs, qr8Var.A1, 1800.0f, qr8Var.z1);
            while (true) {
                f = qr8Var.z1;
                float f2 = qr8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                qr8Var.z1 = f - f2;
            }
            qr8Var.y1.setTranslate(f, 0.0f);
            qr8Var.x1.setLocalMatrix(qr8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        j75 j75Var = this.g3;
        j75Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        j75Var.b(eyb.u0(eyb.c5, this.o2));
        j75Var.draw(canvas);
    }
}
