package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class fpd extends c14 {
    public final hpd l2;

    public fpd(hpd hpdVar, Context context) {
        super(context);
        this.l2 = hpdVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cb4 cb4Var = this.l2.M;
        if (cb4Var != null && cb4Var.getVisibility() == 0) {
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
