package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class e11 extends iz7 {
    public final boolean g0;
    public final k11 h0;

    public e11(k11 k11Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = k11Var;
        this.g0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k11 k11Var = this.h0;
        k11Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        k11Var.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            k11 k11Var = this.h0;
            if (y < k11Var.t0.getBounds().top) {
                k11Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        k11 k11Var = this.h0;
        k11Var.p1 = size;
        k11Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(k11Var.p1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
