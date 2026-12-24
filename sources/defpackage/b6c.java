package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class b6c extends h14 {
    public final d6c l2;

    public b6c(d6c d6cVar, Context context) {
        super(context);
        this.l2 = d6cVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ib4 ib4Var = this.l2.M;
        if (ib4Var != null && ib4Var.getVisibility() == 0) {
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
