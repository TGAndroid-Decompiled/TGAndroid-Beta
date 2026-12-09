package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class qq8 extends hf9 {
    public final q65 g3;
    public long h3;
    public final wq8 i3;

    public qq8(wq8 wq8Var, Context context) {
        super(context, null);
        this.i3 = wq8Var;
        this.g3 = new q65(8);
    }

    @Override
    public final boolean J0(float f) {
        if (f >= this.i3.u1 + bm.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        wq8 wq8Var = this.i3;
        if (wq8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            wq8Var.z1 = j07.d((float) abs, wq8Var.A1, 1800.0f, wq8Var.z1);
            while (true) {
                f = wq8Var.z1;
                float f2 = wq8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                wq8Var.z1 = f - f2;
            }
            wq8Var.y1.setTranslate(f, 0.0f);
            wq8Var.x1.setLocalMatrix(wq8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        q65 q65Var = this.g3;
        q65Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        q65Var.b(nwb.w0(nwb.i5, this.o2));
        q65Var.draw(canvas);
    }
}
