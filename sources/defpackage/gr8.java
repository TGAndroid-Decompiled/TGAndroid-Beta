package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class gr8 extends ag9 {
    public final g75 g3;
    public long h3;
    public final mr8 i3;

    public gr8(mr8 mr8Var, Context context) {
        super(context, null);
        this.i3 = mr8Var;
        this.g3 = new g75(8);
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
        mr8 mr8Var = this.i3;
        if (mr8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            mr8Var.z1 = go4.A((float) abs, mr8Var.A1, 1800.0f, mr8Var.z1);
            while (true) {
                f = mr8Var.z1;
                float f2 = mr8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                mr8Var.z1 = f - f2;
            }
            mr8Var.y1.setTranslate(f, 0.0f);
            mr8Var.x1.setLocalMatrix(mr8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        g75 g75Var = this.g3;
        g75Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        g75Var.b(vxb.u0(vxb.c5, this.o2));
        g75Var.draw(canvas);
    }
}
