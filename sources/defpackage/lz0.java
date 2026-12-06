package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class lz0 extends xp7 {
    public final boolean c0;
    public final rz0 d0;

    public lz0(rz0 rz0Var, Context context, boolean z, boolean z2) {
        super(context);
        this.d0 = rz0Var;
        this.c0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rz0 rz0Var = this.d0;
        rz0Var.M0(canvas, this);
        super.dispatchDraw(canvas);
        rz0Var.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            rz0 rz0Var = this.d0;
            if (y < rz0Var.q0.getBounds().top) {
                rz0Var.dismiss();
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
        rz0 rz0Var = this.d0;
        rz0Var.m1 = size;
        rz0Var.I0(i, i2);
        if (this.c0) {
            i2 = View.MeasureSpec.makeMeasureSpec(rz0Var.m1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
