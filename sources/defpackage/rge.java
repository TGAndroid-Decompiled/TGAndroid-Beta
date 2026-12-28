package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class rge extends ay3 {
    public final tge l2;

    public rge(tge tgeVar, Context context) {
        super(context);
        this.l2 = tgeVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m74 m74Var = this.l2.M;
        if (m74Var != null && m74Var.getVisibility() == 0) {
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
