package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class ty0 extends qo7 {
    public final boolean s0;
    public final zy0 t0;

    public ty0(zy0 zy0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.t0 = zy0Var;
        this.s0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zy0 zy0Var = this.t0;
        zy0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        zy0Var.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            zy0 zy0Var = this.t0;
            if (y < zy0Var.q0.getBounds().top) {
                zy0Var.dismiss();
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
        zy0 zy0Var = this.t0;
        zy0Var.m1 = size;
        zy0Var.I0(i, i2);
        if (this.s0) {
            i2 = View.MeasureSpec.makeMeasureSpec(zy0Var.m1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
