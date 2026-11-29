package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class hz0 extends jn7 {
    public final boolean s0;
    public final nz0 t0;

    public hz0(nz0 nz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.t0 = nz0Var;
        this.s0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nz0 nz0Var = this.t0;
        nz0Var.S0(canvas, this);
        super.dispatchDraw(canvas);
        nz0Var.R0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            nz0 nz0Var = this.t0;
            if (y < nz0Var.s0.getBounds().top) {
                nz0Var.dismiss();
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
        nz0 nz0Var = this.t0;
        nz0Var.q1 = size;
        nz0Var.O0(i, i2);
        if (this.s0) {
            i2 = View.MeasureSpec.makeMeasureSpec(nz0Var.q1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
