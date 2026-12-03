package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class nrb extends ow3 {
    public final prb i2;

    public nrb(prb prbVar, Context context) {
        super(context);
        this.i2 = prbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i64 i64Var = this.i2.J;
        if (i64Var != null && i64Var.getVisibility() == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
