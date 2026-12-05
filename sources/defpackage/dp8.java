package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class dp8 extends td9 {
    public final g55 f3;
    public long g3;
    public final jp8 h3;

    public dp8(jp8 jp8Var, Context context) {
        super(context, null);
        this.h3 = jp8Var;
        this.f3 = new g55(8);
    }

    @Override
    public final boolean I0(float f) {
        if (f >= this.h3.u1 + pl.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        jp8 jp8Var = this.h3;
        if (jp8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            jp8Var.z1 = wx6.d((float) abs, jp8Var.A1, 1800.0f, jp8Var.z1);
            while (true) {
                f = jp8Var.z1;
                float f2 = jp8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                jp8Var.z1 = f - f2;
            }
            jp8Var.y1.setTranslate(f, 0.0f);
            jp8Var.x1.setLocalMatrix(jp8Var.y1);
            l1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - pl.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        g55 g55Var = this.f3;
        g55Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        g55Var.b(lvb.v0(lvb.i5, this.o2));
        g55Var.draw(canvas);
    }
}
