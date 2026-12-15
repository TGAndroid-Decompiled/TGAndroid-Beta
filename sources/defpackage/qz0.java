package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class qz0 extends rr7 {
    public final boolean d0;
    public final wz0 e0;

    public qz0(wz0 wz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.e0 = wz0Var;
        this.d0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wz0 wz0Var = this.e0;
        wz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        wz0Var.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            wz0 wz0Var = this.e0;
            if (y < wz0Var.q0.getBounds().top) {
                wz0Var.dismiss();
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
        wz0 wz0Var = this.e0;
        wz0Var.m1 = size;
        wz0Var.I0(i, i2);
        if (this.d0) {
            i2 = View.MeasureSpec.makeMeasureSpec(wz0Var.m1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
