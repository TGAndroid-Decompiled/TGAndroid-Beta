package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class d11 extends uy7 {
    public final boolean g0;
    public final j11 h0;

    public d11(j11 j11Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = j11Var;
        this.g0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        j11 j11Var = this.h0;
        j11Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        j11Var.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            j11 j11Var = this.h0;
            if (y < j11Var.t0.getBounds().top) {
                j11Var.dismiss();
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
        j11 j11Var = this.h0;
        j11Var.p1 = size;
        j11Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(j11Var.p1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
