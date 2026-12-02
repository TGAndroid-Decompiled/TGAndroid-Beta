package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class fz0 extends gp7 {
    public final boolean w0;
    public final lz0 x0;

    public fz0(lz0 lz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.x0 = lz0Var;
        this.w0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lz0 lz0Var = this.x0;
        lz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        lz0Var.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            lz0 lz0Var = this.x0;
            if (y < lz0Var.q0.getBounds().top) {
                lz0Var.dismiss();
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
        lz0 lz0Var = this.x0;
        lz0Var.m1 = size;
        lz0Var.I0(i, i2);
        if (this.w0) {
            i2 = View.MeasureSpec.makeMeasureSpec(lz0Var.m1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
