package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class u4c extends f14 {
    public final w4c l2;

    public u4c(w4c w4cVar, Context context) {
        super(context);
        this.l2 = w4cVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gb4 gb4Var = this.l2.M;
        if (gb4Var != null && gb4Var.getVisibility() == 0) {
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
