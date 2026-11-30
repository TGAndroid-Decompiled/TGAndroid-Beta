package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class iy0 extends qn7 {
    public final boolean s0;
    public final oy0 t0;

    public iy0(oy0 oy0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.t0 = oy0Var;
        this.s0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        oy0 oy0Var = this.t0;
        oy0Var.S0(canvas, this);
        super.dispatchDraw(canvas);
        oy0Var.R0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            oy0 oy0Var = this.t0;
            if (y < oy0Var.s0.getBounds().top) {
                oy0Var.dismiss();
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
        oy0 oy0Var = this.t0;
        oy0Var.q1 = size;
        oy0Var.O0(i, i2);
        if (this.s0) {
            i2 = View.MeasureSpec.makeMeasureSpec(oy0Var.q1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
