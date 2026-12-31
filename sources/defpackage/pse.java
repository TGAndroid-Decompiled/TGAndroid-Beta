package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class pse extends kw3 {
    public final rse l2;

    public pse(rse rseVar, Context context) {
        super(context);
        this.l2 = rseVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.l2.M;
        if (o54Var != null && o54Var.getVisibility() == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l2.m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l2.m();
    }
}
