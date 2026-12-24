package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fyb extends ox3 {
    public final hyb i2;

    public fyb(hyb hybVar, Context context) {
        super(context);
        this.i2 = hybVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d74 d74Var = this.i2.J;
        if (d74Var != null && d74Var.getVisibility() == 0) {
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
