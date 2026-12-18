package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class e01 extends xx7 {
    public final boolean g0;
    public final k01 h0;

    public e01(k01 k01Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = k01Var;
        this.g0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k01 k01Var = this.h0;
        k01Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        k01Var.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            k01 k01Var = this.h0;
            if (y < k01Var.t0.getBounds().top) {
                k01Var.dismiss();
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
        k01 k01Var = this.h0;
        k01Var.p1 = size;
        k01Var.I0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(k01Var.p1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
