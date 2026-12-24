package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class mz0 extends ws7 {
    public final boolean d0;
    public final sz0 e0;

    public mz0(sz0 sz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.e0 = sz0Var;
        this.d0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sz0 sz0Var = this.e0;
        sz0Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        sz0Var.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            sz0 sz0Var = this.e0;
            if (y < sz0Var.q0.getBounds().top) {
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
        sz0 sz0Var = this.e0;
        sz0Var.m1 = size;
        sz0Var.J0(i, i2);
        if (this.d0) {
            i2 = View.MeasureSpec.makeMeasureSpec(sz0Var.m1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
