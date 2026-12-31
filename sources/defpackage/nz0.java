package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class nz0 extends yo7 {
    public final boolean g0;
    public final sz0 h0;

    public nz0(sz0 sz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = sz0Var;
        this.g0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sz0 sz0Var = this.h0;
        sz0Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        sz0Var.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            sz0 sz0Var = this.h0;
            if (y < sz0Var.t0.getBounds().top) {
                sz0Var.dismiss();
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
        sz0 sz0Var = this.h0;
        sz0Var.p1 = size;
        sz0Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(sz0Var.p1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
