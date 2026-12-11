package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
public final class gq8 extends ye9 {
    public final q65 g3;
    public long h3;
    public final mq8 i3;

    public gq8(mq8 mq8Var, Context context) {
        super(context, null);
        this.i3 = mq8Var;
        this.g3 = new q65(8);
    }

    @Override
    public final boolean J0(float f) {
        if (f >= this.i3.u1 + am.m) {
            return true;
        }
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        mq8 mq8Var = this.i3;
        if (mq8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            mq8Var.z1 = xz6.d((float) abs, mq8Var.A1, 1800.0f, mq8Var.z1);
            while (true) {
                f = mq8Var.z1;
                float f2 = mq8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                }
                mq8Var.z1 = f - f2;
            }
            mq8Var.y1.setTranslate(f, 0.0f);
            mq8Var.x1.setLocalMatrix(mq8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - am.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        q65 q65Var = this.g3;
        q65Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        q65Var.b(jwb.w0(jwb.i5, this.o2));
        q65Var.draw(canvas);
    }
}
